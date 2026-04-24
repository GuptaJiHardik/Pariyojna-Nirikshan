package com.pn.dto.request;
import jakarta.validation.constraints.*;
public record RegisterRequest(
    @NotBlank @Size(min=3,max=50) String username,
    @NotBlank @Email String email,
    @NotBlank @Size(min=8) String password,
    @NotBlank String firstName,
    @NotBlank String lastName,
    String phone, String designation, String department,
    Long ministryId
) {}
