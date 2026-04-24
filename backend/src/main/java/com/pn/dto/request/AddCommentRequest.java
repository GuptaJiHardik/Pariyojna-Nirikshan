package com.pn.dto.request;
import jakarta.validation.constraints.NotBlank;
public record AddCommentRequest(@NotBlank String commentText, Long parentId, boolean internal) {}
