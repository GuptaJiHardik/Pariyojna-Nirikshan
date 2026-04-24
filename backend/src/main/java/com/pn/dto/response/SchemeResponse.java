package com.pn.dto.response;
import java.math.BigDecimal;
import java.time.*;
public record SchemeResponse(Long id, String code, String name, String description, BigDecimal budgetAllocated, LocalDate startDate, LocalDate endDate, Long ministryId, String ministryName, boolean isActive) {}
