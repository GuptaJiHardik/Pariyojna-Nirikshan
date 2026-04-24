package com.pn.dto.request;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record CreateSchemeRequest(@NotBlank String code, @NotBlank String name, String description, BigDecimal budgetAllocated, LocalDate startDate, LocalDate endDate, Long ministryId) {}
