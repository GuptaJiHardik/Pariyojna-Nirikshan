package com.pn.service;
import com.pn.domain.entity.AuditLog;
import com.pn.domain.enums.AuditAction;
import com.pn.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor
public class AuditService {
    private final AuditLogRepository repo;
    @Async
    public void log(Long actorId, String actorUsername, AuditAction action, String entityType, Long entityId){
        repo.save(AuditLog.builder().actorId(actorId).actorUsername(actorUsername).action(action).entityType(entityType).entityId(entityId).build());
    }
    @Async
    public void log(Long actorId, String actorUsername, AuditAction action, String entityType, Long entityId, String oldVal, String newVal){
        repo.save(AuditLog.builder().actorId(actorId).actorUsername(actorUsername).action(action).entityType(entityType).entityId(entityId).oldValue(oldVal).newValue(newVal).build());
    }
}
