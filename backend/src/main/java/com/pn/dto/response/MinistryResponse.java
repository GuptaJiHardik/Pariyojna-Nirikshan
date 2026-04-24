package com.pn.dto.response;
import java.time.Instant;
public record MinistryResponse(Long id, String code, String name, String description, String headName, String address, boolean isActive, Instant createdAt) {}
