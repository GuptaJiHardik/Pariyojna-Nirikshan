package com.pn.controller;
import com.pn.dto.response.*;
import com.pn.repository.AuditLogRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;
@RestController @RequestMapping("/api/v1/admin") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class AdminController {
    private final AuditLogRepository auditRepo;
    @GetMapping("/audit-logs")
    public ResponseEntity<ApiResponse<PagedResponse<AuditLogResponse>>> auditLogs(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="50") int size){
        Page<com.pn.domain.entity.AuditLog> p = auditRepo.findByOrderByCreatedAtDesc(PageRequest.of(page,size));
        var content = p.getContent().stream().map(a->new AuditLogResponse(a.getId(),a.getActorId(),a.getActorUsername(),a.getAction(),a.getEntityType(),a.getEntityId(),a.getOldValue(),a.getNewValue(),a.getIpAddress(),a.getCreatedAt())).collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.of(p,content)));
    }
}
