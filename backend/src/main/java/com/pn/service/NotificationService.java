package com.pn.service;
import com.pn.domain.entity.*;
import com.pn.domain.enums.*;
import com.pn.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor @Slf4j
public class NotificationService {
    private final NotificationRepository repo;
    private final SimpMessagingTemplate ws;
    @Async
    public void send(User recipient, String title, String message, NotificationType type, Long refId, String refType){
        Notification n = repo.save(Notification.builder().recipient(recipient).title(title).message(message).notificationType(type).referenceId(refId).referenceType(refType).build());
        try { ws.convertAndSendToUser(recipient.getUsername(),"/queue/notifications", n); } catch(Exception e){ log.warn("WS send failed: {}",e.getMessage()); }
    }
    @Async
    public void notifyStatusChange(Proposal p, ProposalStatus oldStatus, ProposalStatus newStatus){
        String msg = "Proposal '"+p.getTitle()+"' status changed from "+oldStatus.getDisplay()+" to "+newStatus.getDisplay();
        send(p.getSubmittedBy(),"Status Updated",msg,NotificationType.STATUS_UPDATED,p.getId(),"PROPOSAL");
        if(p.getAssignedReviewer()!=null && !p.getAssignedReviewer().getId().equals(p.getSubmittedBy().getId()))
            send(p.getAssignedReviewer(),"Proposal Updated",msg,NotificationType.STATUS_UPDATED,p.getId(),"PROPOSAL");
    }
    @Async
    public void notifyNewProposal(Proposal p){
        send(p.getSubmittedBy(),"Proposal Submitted","Your proposal '"+p.getTitle()+"' has been submitted ("+p.getProposalNumber()+")",NotificationType.PROPOSAL_SUBMITTED,p.getId(),"PROPOSAL");
    }
    @Async
    public void notifyReviewerAssigned(Proposal p){
        if(p.getAssignedReviewer()==null) return;
        send(p.getAssignedReviewer(),"Proposal Assigned","Proposal '"+p.getTitle()+"' has been assigned to you for review",NotificationType.PROPOSAL_ASSIGNED,p.getId(),"PROPOSAL");
    }
    @Async
    public void notifyOverdue(Proposal p){
        send(p.getSubmittedBy(),"Proposal Overdue","Your proposal '"+p.getTitle()+"' is past its deadline",NotificationType.DEADLINE_APPROACHING,p.getId(),"PROPOSAL");
    }
    @Async
    public void notifyDeadlineApproaching(Proposal p, int days){
        send(p.getSubmittedBy(),"Deadline Approaching","Proposal '"+p.getTitle()+"' deadline is in "+days+" days",NotificationType.DEADLINE_APPROACHING,p.getId(),"PROPOSAL");
    }
}
