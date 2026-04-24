package com.pn.dto.response;
import com.pn.domain.enums.DocumentCategory;
import java.time.Instant;
public record DocumentResponse(Long id, String fileName, String originalName, String fileUrl, String fileType, Long fileSizeBytes, DocumentCategory documentCategory, int version, String uploadedByName, Instant uploadedAt) {}
