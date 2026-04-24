package com.pn.domain.entity;
import com.pn.domain.enums.NotificationType;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="notifications")
@Data @Builder @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(onlyExplicitlyIncluded=true)
public class Notification {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @EqualsAndHashCode.Include private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="recipient_id",nullable=false) private User recipient;
    @Column(nullable=false,length=200) private String title;
    @Column(nullable=false,columnDefinition="TEXT") private String message;
    @Enumerated(EnumType.STRING) @Column(name="notification_type",nullable=false,length=50) private NotificationType notificationType;
    @Column(name="reference_id") private Long referenceId;
    @Column(name="reference_type",length=50) private String referenceType;
    @Column(name="is_read",nullable=false) @Builder.Default private Boolean isRead=false;
    @Column(name="read_at") private Instant readAt;
    @Column(name="created_at",nullable=false) @Builder.Default private Instant createdAt=Instant.now();
}
