package com.pn.dto.request;
import com.pn.domain.enums.Priority;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record CreateProposalRequest(
    @NotBlank @Size(max=300) String title,
    @NotBlank String description,
    String objectives, String expectedOutcome,
    BigDecimal estimatedBudget,
    @NotNull Long schemeId,
    Priority priority,
    LocalDate deadlineDate
) {}
