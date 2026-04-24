package com.pn.dto.request;
import com.pn.domain.enums.ProposalStatus;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record ChangeStatusRequest(@NotNull ProposalStatus newStatus, String remark, BigDecimal approvedBudget) {}
