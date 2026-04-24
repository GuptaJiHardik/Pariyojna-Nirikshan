package com.pn.controller;
import com.pn.dto.request.CreateSchemeRequest;
import com.pn.dto.response.*;
import com.pn.service.SchemeService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/schemes") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class SchemeController {
    private final SchemeService service;
    @GetMapping public ResponseEntity<ApiResponse<List<SchemeResponse>>> getAll(){ return ResponseEntity.ok(ApiResponse.ok(service.getAll())); }
    @GetMapping("/ministry/{id}") public ResponseEntity<ApiResponse<List<SchemeResponse>>> getByMinistry(@PathVariable Long id){ return ResponseEntity.ok(ApiResponse.ok(service.getByMinistry(id))); }
    @PostMapping @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<ApiResponse<SchemeResponse>> create(@Valid @RequestBody CreateSchemeRequest req){ return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(service.create(req))); }
}
