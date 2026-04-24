package com.pn.dto.response;
import com.pn.domain.enums.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.List;
public record ProposalDetailResponse(Long id, String proposalNumber, String title, String description, String objectives, String expectedOutcome, BigDecimal estimatedBudget, BigDecimal approvedBudget, ProposalStatus currentStatus, String statusDisplay, Priority priority, Long schemeId, String schemeName, Long ministryId, String ministryName, Long submittedById, String submittedByName, Long assignedReviewerId, String assignedReviewerName, LocalDate deadlineDate, Instant submissionDate, Instant approvedAt, Instant rejectedAt, Instant completedAt, String rejectionReason, String remarks, boolean isOverdue, List<StatusHistoryResponse> statusHistory, List<DocumentResponse> documents, Instant createdAt, Instant updatedAt) {}
