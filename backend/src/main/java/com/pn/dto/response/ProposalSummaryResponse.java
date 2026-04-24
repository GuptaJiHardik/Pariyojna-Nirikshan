package com.pn.dto.response;
import com.pn.domain.enums.*;
import java.math.BigDecimal;
import java.time.*;
public record ProposalSummaryResponse(Long id, String proposalNumber, String title, ProposalStatus currentStatus, String statusDisplay, Priority priority, String submittedByName, String ministryName, String schemeName, String assignedReviewerName, LocalDate deadlineDate, boolean isOverdue, Instant createdAt, Instant updatedAt) {}
