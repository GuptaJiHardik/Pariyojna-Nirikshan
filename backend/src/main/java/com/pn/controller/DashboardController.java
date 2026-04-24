package com.pn.controller;
import com.pn.dto.response.*;
import com.pn.service.DashboardService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/dashboard") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class DashboardController {
    private final DashboardService service;
    @GetMapping("/stats") public ResponseEntity<ApiResponse<DashboardStatsResponse>> stats(){ return ResponseEntity.ok(ApiResponse.ok(service.getStats())); }
    @GetMapping("/overdue") public ResponseEntity<ApiResponse<List<ProposalSummaryResponse>>> overdue(){ return ResponseEntity.ok(ApiResponse.ok(service.getOverdue())); }
}
