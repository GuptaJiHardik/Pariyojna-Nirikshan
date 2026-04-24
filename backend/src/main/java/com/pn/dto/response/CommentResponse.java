package com.pn.dto.response;
import java.time.Instant;
import java.util.List;
public record CommentResponse(Long id, String commentText, Long authorId, String authorName, Long parentId, boolean isInternal, List<CommentResponse> replies, Instant createdAt) {}
