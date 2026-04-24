package com.pn.dto.request;
import jakarta.validation.constraints.NotNull;
public record AssignReviewerRequest(@NotNull Long reviewerId) {}
