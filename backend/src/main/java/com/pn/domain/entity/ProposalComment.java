package com.pn.domain.entity;
import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Id;
import org.springframework.data.annotation.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
import java.util.*;
@Entity @Table(name="proposal_comments") @EntityListeners(AuditingEntityListener.class)
@Data @Builder @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(onlyExplicitlyIncluded=true) @ToString(exclude="replies")
public class ProposalComment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="proposal_id",nullable=false) private Proposal proposal;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="parent_id") private ProposalComment parent;
    @OneToMany(mappedBy="parent",cascade=CascadeType.ALL,fetch=FetchType.LAZY) @Builder.Default private List<ProposalComment> replies=new ArrayList<>();
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="author_id",nullable=false) private User author;
    @Column(name="comment_text",columnDefinition="TEXT",nullable=false) private String commentText;
    @Column(name="is_internal",nullable=false) @Builder.Default private Boolean isInternal=false;
    @Column(name="is_deleted",nullable=false) @Builder.Default private Boolean isDeleted=false;
    @CreatedDate @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
    @LastModifiedDate @Column(name="updated_at",nullable=false) private Instant updatedAt;
}
