package com.pn.controller;
import com.pn.dto.request.AddCommentRequest;
import com.pn.dto.response.*;
import com.pn.security.SecurityUtils;
import com.pn.service.CommentService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/proposals/{proposalId}/comments") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class CommentController {
    private final CommentService service;
    @GetMapping public ResponseEntity<ApiResponse<List<CommentResponse>>> get(@PathVariable Long proposalId){ return ResponseEntity.ok(ApiResponse.ok(service.getComments(proposalId))); }
    @PostMapping public ResponseEntity<ApiResponse<CommentResponse>> add(@PathVariable Long proposalId, @Valid @RequestBody AddCommentRequest req){ return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(service.add(proposalId,req,SecurityUtils.getCurrentId()))); }
    @DeleteMapping("/{commentId}") public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long proposalId, @PathVariable Long commentId){ service.delete(commentId,SecurityUtils.getCurrentId()); return ResponseEntity.ok(ApiResponse.ok("Comment deleted")); }
}
