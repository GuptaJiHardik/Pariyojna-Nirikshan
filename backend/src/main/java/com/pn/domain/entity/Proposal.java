package com.pn.domain.entity;
import com.pn.domain.enums.*;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.annotation.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@Entity @Table(name="proposals") @EntityListeners(AuditingEntityListener.class)
@Data @Builder @NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded=true) @ToString(exclude={"statusHistory","comments","documents"})
public class Proposal {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @Column(name="proposal_number",unique=true,nullable=false,length=30) private String proposalNumber;
    @Column(nullable=false,length=300) private String title;
    @Column(columnDefinition="TEXT",nullable=false) private String description;
    @Column(columnDefinition="TEXT") private String objectives;
    @Column(name="expected_outcome",columnDefinition="TEXT") private String expectedOutcome;
    @Column(name="estimated_budget",precision=15,scale=2) private BigDecimal estimatedBudget;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="scheme_id",nullable=false) private Scheme scheme;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="submitting_ministry_id",nullable=false) private Ministry submittingMinistry;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="submitted_by_user_id",nullable=false) private User submittedBy;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="assigned_reviewer_id") private User assignedReviewer;
    @Enumerated(EnumType.STRING) @Column(name="current_status",nullable=false,length=50) @Builder.Default private ProposalStatus currentStatus=ProposalStatus.DRAFT;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) @Builder.Default private Priority priority=Priority.NORMAL;
    @Column(name="deadline_date") private LocalDate deadlineDate;
    @Column(name="submission_date") private Instant submissionDate;
    @Column(name="approved_at") private Instant approvedAt;
    @Column(name="rejected_at") private Instant rejectedAt;
    @Column(name="completed_at") private Instant completedAt;
    @Column(name="rejection_reason",columnDefinition="TEXT") private String rejectionReason;
    @Column(name="approved_budget",precision=15,scale=2) private BigDecimal approvedBudget;
    @Column(columnDefinition="TEXT") private String remarks;
    @Column(name="is_overdue",nullable=false) @Builder.Default private Boolean isOverdue=false;
    @OneToMany(mappedBy="proposal",cascade=CascadeType.ALL,fetch=FetchType.LAZY) @OrderBy("changedAt DESC") @Builder.Default private List<ProposalStatusHistory> statusHistory=new ArrayList<>();
    @OneToMany(mappedBy="proposal",cascade=CascadeType.ALL,fetch=FetchType.LAZY) @Builder.Default private List<ProposalComment> comments=new ArrayList<>();
    @OneToMany(mappedBy="proposal",cascade=CascadeType.ALL,fetch=FetchType.LAZY) @Builder.Default private List<ProposalDocument> documents=new ArrayList<>();
    @CreatedDate @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
    @LastModifiedDate @Column(name="updated_at",nullable=false) private Instant updatedAt;
}
