package com.pn.dto.request;
import jakarta.validation.constraints.*;
public record LoginRequest(@NotBlank String usernameOrEmail, @NotBlank String password) {}
