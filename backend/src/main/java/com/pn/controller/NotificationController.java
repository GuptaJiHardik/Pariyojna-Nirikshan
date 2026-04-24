package com.pn.controller;
import com.pn.dto.response.*;
import com.pn.repository.NotificationRepository;
import com.pn.security.SecurityUtils;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;
@RestController @RequestMapping("/api/v1/notifications") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class NotificationController {
    private final NotificationRepository repo;
    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<NotificationResponse>>> list(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size){
        Long uid=SecurityUtils.getCurrentId();
        Page<com.pn.domain.entity.Notification> p=repo.findByRecipientIdOrderByCreatedAtDesc(uid,PageRequest.of(page,size));
        var content=p.getContent().stream().map(n->new NotificationResponse(n.getId(),n.getTitle(),n.getMessage(),n.getNotificationType(),n.getReferenceId(),n.getIsRead(),n.getCreatedAt())).collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.of(p,content)));
    }
    @GetMapping("/unread-count")
    public ResponseEntity<ApiResponse<Map<String,Long>>> unreadCount(){
        return ResponseEntity.ok(ApiResponse.ok(Map.of("count",repo.countByRecipientIdAndIsReadFalse(SecurityUtils.getCurrentId()))));
    }
    @Transactional
    @PatchMapping("/read-all")
    public ResponseEntity<ApiResponse<String>> readAll(){ repo.markAllRead(SecurityUtils.getCurrentId()); return ResponseEntity.ok(ApiResponse.ok("All marked read")); }
    @Transactional
    @PatchMapping("/{id}/read")
    public ResponseEntity<ApiResponse<String>> readOne(@PathVariable Long id){
        repo.findById(id).ifPresent(n->{ n.setIsRead(true); n.setReadAt(Instant.now()); repo.save(n); });
        return ResponseEntity.ok(ApiResponse.ok("Marked read"));
    }
}
