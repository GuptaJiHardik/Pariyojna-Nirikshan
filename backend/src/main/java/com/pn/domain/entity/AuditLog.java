package com.pn.domain.entity;
import com.pn.domain.enums.AuditAction;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="audit_logs")
@Data @Builder @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(onlyExplicitlyIncluded=true)
public class AuditLog {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @Column(name="actor_id") private Long actorId;
    @Column(name="actor_username",length=50) private String actorUsername;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=100) private AuditAction action;
    @Column(name="entity_type",length=50) private String entityType;
    @Column(name="entity_id") private Long entityId;
    @Column(name="old_value",columnDefinition="TEXT") private String oldValue;
    @Column(name="new_value",columnDefinition="TEXT") private String newValue;
    @Column(name="ip_address",length=45) private String ipAddress;
    @Column(name="created_at",nullable=false) @Builder.Default private Instant createdAt=Instant.now();
}
