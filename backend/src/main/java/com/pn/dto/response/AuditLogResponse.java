package com.pn.dto.response;
import com.pn.domain.enums.AuditAction;
import java.time.Instant;
public record AuditLogResponse(Long id, Long actorId, String actorUsername, AuditAction action, String entityType, Long entityId, String oldValue, String newValue, String ipAddress, Instant createdAt) {}
