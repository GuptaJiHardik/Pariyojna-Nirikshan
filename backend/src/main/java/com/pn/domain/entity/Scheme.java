package com.pn.domain.entity;
import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Id;
import org.springframework.data.annotation.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.math.BigDecimal;
import java.time.*;
@Entity @Table(name="schemes") @EntityListeners(AuditingEntityListener.class)
@Data @Builder @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(onlyExplicitlyIncluded=true)
public class Scheme {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @Column(unique=true,nullable=false,length=30) private String code;
    @Column(nullable=false,length=200) private String name;
    @Column(columnDefinition="TEXT") private String description;
    @Column(name="budget_allocated",precision=15,scale=2) private BigDecimal budgetAllocated;
    @Column(name="start_date") private LocalDate startDate;
    @Column(name="end_date") private LocalDate endDate;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ministry_id") private Ministry ministry;
    @Column(name="is_active",nullable=false) @Builder.Default private Boolean isActive=true;
    @CreatedDate @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
    @LastModifiedDate @Column(name="updated_at",nullable=false) private Instant updatedAt;
}
