package com.pn.controller;
import com.pn.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/reports") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class ReportController {
    @GetMapping("/proposals/excel")
    public ResponseEntity<ApiResponse<String>> excel(){
        return ResponseEntity.ok(ApiResponse.ok("Excel export - implement with Apache POI"));
    }
    @GetMapping("/proposals/pdf")
    public ResponseEntity<ApiResponse<String>> pdf(){ return ResponseEntity.ok(ApiResponse.ok("PDF export - implement with iText")); }
}
