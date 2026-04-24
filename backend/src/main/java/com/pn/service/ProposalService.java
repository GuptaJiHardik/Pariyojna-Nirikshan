package com.pn.service;
import com.pn.domain.entity.*;
import com.pn.domain.enums.*;
import com.pn.dto.request.*;
import com.pn.dto.response.*;
import com.pn.exception.*;
import com.pn.repository.*;
import com.pn.security.SecurityUtils;
import com.pn.util.ProposalNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor
public class ProposalService {
    private final ProposalRepository repo;
    private final SchemeRepository schemeRepo;
    private final UserRepository userRepo;
    private final ProposalStatusHistoryRepository histRepo;
    private final NotificationService notif;
    private final AuditService audit;
    private final ProposalNumberGenerator numGen;
    private final UserService userService;

    public ProposalSummaryResponse toSummary(Proposal p){
        return new ProposalSummaryResponse(p.getId(),p.getProposalNumber(),p.getTitle(),p.getCurrentStatus(),p.getCurrentStatus().getDisplay(),p.getPriority(),p.getSubmittedBy().getFullName(),p.getSubmittingMinistry().getName(),p.getScheme().getName(),p.getAssignedReviewer()!=null?p.getAssignedReviewer().getFullName():null,p.getDeadlineDate(),p.getIsOverdue(),p.getCreatedAt(),p.getUpdatedAt());
    }

    public ProposalDetailResponse toDetail(Proposal p){
        List<StatusHistoryResponse> hist = histRepo.findByProposalIdOrderByChangedAtDesc(p.getId()).stream()
            .map(h->new StatusHistoryResponse(h.getId(),h.getOldStatus(),h.getNewStatus(),h.getOldStatus()!=null?h.getOldStatus().getDisplay():null,h.getNewStatus().getDisplay(),h.getChangedBy().getFullName(),h.getRemarks(),h.getChangedAt())).collect(Collectors.toList());
        List<DocumentResponse> docs = p.getDocuments().stream().filter(ProposalDocument::getIsActive)
            .map(d->new DocumentResponse(d.getId(),d.getFileName(),d.getOriginalName(),d.getFileUrl(),d.getFileType(),d.getFileSizeBytes(),d.getDocumentCategory(),d.getVersion(),d.getUploadedBy().getFullName(),d.getUploadedAt())).collect(Collectors.toList());
        return new ProposalDetailResponse(p.getId(),p.getProposalNumber(),p.getTitle(),p.getDescription(),p.getObjectives(),p.getExpectedOutcome(),p.getEstimatedBudget(),p.getApprovedBudget(),p.getCurrentStatus(),p.getCurrentStatus().getDisplay(),p.getPriority(),p.getScheme().getId(),p.getScheme().getName(),p.getSubmittingMinistry().getId(),p.getSubmittingMinistry().getName(),p.getSubmittedBy().getId(),p.getSubmittedBy().getFullName(),p.getAssignedReviewer()!=null?p.getAssignedReviewer().getId():null,p.getAssignedReviewer()!=null?p.getAssignedReviewer().getFullName():null,p.getDeadlineDate(),p.getSubmissionDate(),p.getApprovedAt(),p.getRejectedAt(),p.getCompletedAt(),p.getRejectionReason(),p.getRemarks(),p.getIsOverdue(),hist,docs,p.getCreatedAt(),p.getUpdatedAt());
    }

    @Transactional
    public ProposalDetailResponse create(CreateProposalRequest req, Long userId){
        User user = userService.getById(userId);
        Scheme scheme = schemeRepo.findById(req.schemeId()).orElseThrow(()->new ResourceNotFoundException("Scheme",req.schemeId()));
        if(user.getMinistry()==null) throw new BadRequestException("User is not associated with a ministry");
        Proposal p = Proposal.builder().proposalNumber(numGen.generate()).title(req.title()).description(req.description()).objectives(req.objectives()).expectedOutcome(req.expectedOutcome()).estimatedBudget(req.estimatedBudget()).scheme(scheme).submittingMinistry(user.getMinistry()).submittedBy(user).priority(req.priority()!=null?req.priority():Priority.NORMAL).deadlineDate(req.deadlineDate()).build();
        p = repo.save(p);
        recordHistory(p,null,ProposalStatus.DRAFT,user,"Proposal created");
        audit.log(userId,user.getUsername(),AuditAction.PROPOSAL_CREATED,"PROPOSAL",p.getId());
        return toDetail(p);
    }

    @Transactional
    public ProposalDetailResponse changeStatus(Long id, ChangeStatusRequest req, Long actorId){
        Proposal p = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Proposal",id));
        User actor = userService.getById(actorId);
        ProposalStatus old = p.getCurrentStatus();
        ProposalStatus next = req.newStatus();
        if(!old.canTransitionTo(next)) throw new InvalidStatusTransitionException(old,next);
        // Check reviewer can only change assigned proposals
        if(SecurityUtils.isReviewer() && !actorId.equals(p.getAssignedReviewer()!=null?p.getAssignedReviewer().getId():-1L))
            throw new UnauthorizedException("You are not assigned to this proposal");
        // Check officer can only act on own proposals
        if(SecurityUtils.isOfficer() && !actorId.equals(p.getSubmittedBy().getId()))
            throw new UnauthorizedException("You can only act on your own proposals");
        p.setCurrentStatus(next);
        if(next==ProposalStatus.SUBMITTED) p.setSubmissionDate(Instant.now());
        else if(next==ProposalStatus.APPROVED){ p.setApprovedAt(Instant.now()); if(req.approvedBudget()!=null) p.setApprovedBudget(req.approvedBudget()); }
        else if(next==ProposalStatus.REJECTED){ p.setRejectedAt(Instant.now()); p.setRejectionReason(req.remark()); }
        else if(next==ProposalStatus.COMPLETED) p.setCompletedAt(Instant.now());
        repo.save(p);
        recordHistory(p,old,next,actor,req.remark());
        notif.notifyStatusChange(p,old,next);
        audit.log(actorId,actor.getUsername(),AuditAction.STATUS_CHANGED,"PROPOSAL",id,old.name(),next.name());
        return toDetail(repo.findById(id).orElseThrow());
    }

    @Transactional
    public ProposalDetailResponse assignReviewer(Long id, AssignReviewerRequest req, Long actorId){
        Proposal p = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Proposal",id));
        User actor = userService.getById(actorId);
        User reviewer = userRepo.findById(req.reviewerId()).orElseThrow(()->new ResourceNotFoundException("User",req.reviewerId()));
        p.setAssignedReviewer(reviewer); repo.save(p);
        notif.notifyReviewerAssigned(p);
        audit.log(actorId,actor.getUsername(),AuditAction.REVIEWER_ASSIGNED,"PROPOSAL",id);
        return toDetail(p);
    }

    @Transactional(readOnly=true)
    public PagedResponse<ProposalSummaryResponse> search(ProposalStatus status, Long ministryId, Long schemeId, String search, int page, int size){
        Pageable pg = PageRequest.of(page,size,Sort.by("createdAt").descending());
        Page<Proposal> result = repo.search(status,ministryId,schemeId,search,pg);
        return PagedResponse.of(result,result.getContent().stream().map(this::toSummary).collect(Collectors.toList()));
    }

    @Transactional(readOnly=true)
    public PagedResponse<ProposalSummaryResponse> getMyProposals(Long userId, int page, int size){
        Pageable pg = PageRequest.of(page,size,Sort.by("createdAt").descending());
        Page<Proposal> result = repo.findBySubmittedById(userId,pg);
        return PagedResponse.of(result,result.getContent().stream().map(this::toSummary).collect(Collectors.toList()));
    }

    @Transactional(readOnly=true)
    public ProposalDetailResponse getById(Long id){
        return toDetail(repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Proposal",id)));
    }

    private void recordHistory(Proposal p, ProposalStatus old, ProposalStatus next, User actor, String remark){
        histRepo.save(ProposalStatusHistory.builder().proposal(p).oldStatus(old).newStatus(next).changedBy(actor).remarks(remark).build());
    }
}
