package com.pn.domain.entity;
import com.pn.domain.enums.ProposalStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="proposal_status_history")
@Data @Builder @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(onlyExplicitlyIncluded=true)
public class ProposalStatusHistory {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="proposal_id",nullable=false) private Proposal proposal;
    @Enumerated(EnumType.STRING) @Column(name="old_status",length=50) private ProposalStatus oldStatus;
    @Enumerated(EnumType.STRING) @Column(name="new_status",nullable=false,length=50) private ProposalStatus newStatus;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="changed_by_id",nullable=false) private User changedBy;
    @Column(columnDefinition="TEXT") private String remarks;
    @Column(name="changed_at",nullable=false) @Builder.Default private Instant changedAt=Instant.now();
}
