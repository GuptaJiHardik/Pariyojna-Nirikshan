package com.pn.service;
import com.pn.domain.entity.*;
import com.pn.domain.enums.*;
import com.pn.dto.request.AddCommentRequest;
import com.pn.dto.response.CommentResponse;
import com.pn.exception.*;
import com.pn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor
public class CommentService {
    private final ProposalCommentRepository repo;
    private final ProposalRepository proposalRepo;
    private final UserService userService;
    private final NotificationService notif;
    private final AuditService audit;
    private CommentResponse toResponse(ProposalComment c){
        List<CommentResponse> replies = c.getReplies().stream().filter(r->!r.getIsDeleted()).map(this::toResponse).collect(Collectors.toList());
        return new CommentResponse(c.getId(),c.getCommentText(),c.getAuthor().getId(),c.getAuthor().getFullName(),c.getParent()!=null?c.getParent().getId():null,c.getIsInternal(),replies,c.getCreatedAt());
    }
    @Transactional(readOnly=true)
    public List<CommentResponse> getComments(Long proposalId){ return repo.findByProposalIdAndParentIsNullAndIsDeletedFalseOrderByCreatedAtAsc(proposalId).stream().map(this::toResponse).collect(Collectors.toList()); }
    @Transactional
    public CommentResponse add(Long proposalId, AddCommentRequest req, Long userId){
        Proposal p = proposalRepo.findById(proposalId).orElseThrow(()->new ResourceNotFoundException("Proposal",proposalId));
        User author = userService.getById(userId);
        ProposalComment parent = req.parentId()!=null ? repo.findById(req.parentId()).orElse(null) : null;
        ProposalComment c = ProposalComment.builder().proposal(p).author(author).commentText(req.commentText()).parent(parent).isInternal(req.internal()).build();
        c = repo.save(c);
        notif.send(p.getSubmittedBy(),"New Comment","Comment added on proposal '"+p.getTitle()+"'",NotificationType.COMMENT_ADDED,proposalId,"PROPOSAL");
        audit.log(userId,author.getUsername(),AuditAction.COMMENT_ADDED,"PROPOSAL",proposalId);
        return toResponse(c);
    }
    @Transactional
    public void delete(Long commentId, Long userId){ ProposalComment c=repo.findById(commentId).orElseThrow(()->new ResourceNotFoundException("Comment",commentId)); if(!c.getAuthor().getId().equals(userId)) throw new UnauthorizedException("Not your comment"); c.setIsDeleted(true); repo.save(c); }
}
