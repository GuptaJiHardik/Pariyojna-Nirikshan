package com.pn.repository;
import com.pn.domain.entity.Notification;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
public interface NotificationRepository extends JpaRepository<Notification,Long> {
    Page<Notification> findByRecipientIdOrderByCreatedAtDesc(Long userId, Pageable pageable);
    long countByRecipientIdAndIsReadFalse(Long userId);
    @Modifying @Query("UPDATE Notification n SET n.isRead=true WHERE n.recipient.id=:uid")
    void markAllRead(@Param("uid") Long userId);
}
