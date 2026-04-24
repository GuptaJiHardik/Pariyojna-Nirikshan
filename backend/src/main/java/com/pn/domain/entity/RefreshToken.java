package com.pn.domain.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="refresh_tokens")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class RefreshToken {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(unique=true,nullable=false,length=500) private String token;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id",nullable=false) private User user;
    @Column(name="expiry_date",nullable=false) private Instant expiryDate;
    @Column(name="is_revoked",nullable=false) @Builder.Default private Boolean isRevoked=false;
    @Column(name="created_at",nullable=false) @Builder.Default private Instant createdAt=Instant.now();
    public boolean isExpired(){ return expiryDate.isBefore(Instant.now()); }
}
