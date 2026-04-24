package com.pn.controller;
import com.pn.dto.request.CreateMinistryRequest;
import com.pn.dto.response.*;
import com.pn.service.MinistryService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/ministries") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class MinistryController {
    private final MinistryService service;
    @GetMapping public ResponseEntity<ApiResponse<List<MinistryResponse>>> getAll(){ return ResponseEntity.ok(ApiResponse.ok(service.getAll())); }
    @GetMapping("/{id}") public ResponseEntity<ApiResponse<MinistryResponse>> getById(@PathVariable Long id){ return ResponseEntity.ok(ApiResponse.ok(service.getById(id))); }
    @PostMapping @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<ApiResponse<MinistryResponse>> create(@Valid @RequestBody CreateMinistryRequest req){ return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(service.create(req))); }
    @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<ApiResponse<MinistryResponse>> update(@PathVariable Long id, @Valid @RequestBody CreateMinistryRequest req){ return ResponseEntity.ok(ApiResponse.ok(service.update(id,req))); }
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<ApiResponse<String>> deactivate(@PathVariable Long id){ service.deactivate(id); return ResponseEntity.ok(ApiResponse.ok("Ministry deactivated")); }
}
