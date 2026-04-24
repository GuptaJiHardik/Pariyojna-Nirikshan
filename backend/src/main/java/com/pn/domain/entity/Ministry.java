package com.pn.domain.entity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.*;
import jakarta.persistence.Id;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
@Entity @Table(name="ministries") @EntityListeners(AuditingEntityListener.class)
@Data @Builder @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(onlyExplicitlyIncluded=true)
public class Ministry {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @Column(unique=true,nullable=false,length=20) private String code;
    @Column(nullable=false,length=200) private String name;
    @Column(columnDefinition="TEXT") private String description;
    @Column(name="head_name",length=100) private String headName;
    @Column(columnDefinition="TEXT") private String address;
    @Column(name="is_active",nullable=false) @Builder.Default private Boolean isActive=true;
    @CreatedDate @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
    @LastModifiedDate @Column(name="updated_at",nullable=false) private Instant updatedAt;
}
