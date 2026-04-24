package com.pn.dto.request;
import jakarta.validation.constraints.*;
public record CreateMinistryRequest(@NotBlank String code, @NotBlank String name, String description, String headName, String address) {}
