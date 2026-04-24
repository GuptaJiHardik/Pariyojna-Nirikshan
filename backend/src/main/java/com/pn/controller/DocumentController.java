package com.pn.controller;
import com.pn.domain.enums.DocumentCategory;
import com.pn.dto.response.*;
import com.pn.security.SecurityUtils;
import com.pn.service.DocumentService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
@RestController @RequiredArgsConstructor @SecurityRequirement(name="bearerAuth")
public class DocumentController {
    private final DocumentService service;
    @PostMapping("/api/v1/proposals/{proposalId}/documents")
    public ResponseEntity<ApiResponse<DocumentResponse>> upload(@PathVariable Long proposalId, @RequestParam("file") MultipartFile file, @RequestParam(required=false) DocumentCategory category) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(service.upload(proposalId,file,category,SecurityUtils.getCurrentId())));
    }
    @GetMapping("/api/v1/proposals/{proposalId}/documents")
    public ResponseEntity<ApiResponse<List<DocumentResponse>>> list(@PathVariable Long proposalId){ return ResponseEntity.ok(ApiResponse.ok(service.getForProposal(proposalId))); }
    @GetMapping("/api/v1/documents/{fileName}/download")
    public ResponseEntity<Resource> download(@PathVariable String fileName) throws IOException {
        var path = service.getFilePath(fileName);
        Resource resource = new PathResource(path);
        String contentType = Files.probeContentType(path);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType!=null?contentType:"application/octet-stream")).header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"").body(resource);
    }
}
