package com.pn.domain.entity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.*;
import jakarta.persistence.Id;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
import java.util.*;
@Entity @Table(name="users") @EntityListeners(AuditingEntityListener.class)
@Data @Builder @NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded=true) @ToString(exclude={"roles","ministry"})
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @Column(unique=true,nullable=false,length=50) private String username;
    @Column(unique=true,nullable=false,length=100) private String email;
    @Column(name="password_hash",nullable=false) private String passwordHash;
    @Column(name="first_name",nullable=false,length=50) private String firstName;
    @Column(name="last_name",nullable=false,length=50) private String lastName;
    @Column(length=15) private String phone;
    @Column(length=100) private String designation;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ministry_id") private Ministry ministry;
    @Column(length=100) private String department;
    @Column(name="profile_picture_url",length=500) private String profilePictureUrl;
    @Column(name="is_active",nullable=false) @Builder.Default private Boolean isActive=true;
    @Column(name="is_email_verified",nullable=false) @Builder.Default private Boolean isEmailVerified=false;
    @Column(name="email_verification_token") private String emailVerificationToken;
    @Column(name="password_reset_token") private String passwordResetToken;
    @Column(name="password_reset_expires") private Instant passwordResetExpires;
    @Column(name="failed_login_attempts") @Builder.Default private Integer failedLoginAttempts=0;
    @Column(name="account_locked_until") private Instant accountLockedUntil;
    @Column(name="last_login_at") private Instant lastLoginAt;
    @ManyToMany(fetch=FetchType.EAGER)
    @JoinTable(name="user_roles",joinColumns=@JoinColumn(name="user_id"),inverseJoinColumns=@JoinColumn(name="role_id"))
    @Builder.Default private Set<Role> roles=new HashSet<>();
    @CreatedDate @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
    @LastModifiedDate @Column(name="updated_at",nullable=false) private Instant updatedAt;
    public String getFullName(){ return firstName+" "+lastName; }
}
