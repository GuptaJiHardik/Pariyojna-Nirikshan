package com.pn.dto.response;
import java.time.Instant;
import java.util.Set;
public record UserResponse(Long id, String username, String email, String firstName, String lastName, String fullName, String phone, String designation, String department, String ministryName, boolean isActive, boolean isEmailVerified, Set<String> roles, Instant createdAt) {}
