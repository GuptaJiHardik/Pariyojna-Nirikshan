package com.pn.controller;
import com.pn.domain.enums.*;
import com.pn.dto.request.*;
import com.pn.dto.response.*;
import com.pn.security.SecurityUtils;
import com.pn.service.ProposalService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/proposals") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class ProposalController {
    private final ProposalService service;
    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<ProposalSummaryResponse>>> search(
        @RequestParam(required=false) ProposalStatus status, @RequestParam(required=false) Long ministryId,
        @RequestParam(required=false) Long schemeId, @RequestParam(required=false) String search,
        @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size){
        return ResponseEntity.ok(ApiResponse.ok(service.search(status,ministryId,schemeId,search,page,size)));
    }
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<PagedResponse<ProposalSummaryResponse>>> myProposals(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size){
        return ResponseEntity.ok(ApiResponse.ok(service.getMyProposals(SecurityUtils.getCurrentId(),page,size)));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProposalDetailResponse>> getById(@PathVariable Long id){
        return ResponseEntity.ok(ApiResponse.ok(service.getById(id)));
    }
    @PostMapping @PreAuthorize("hasRole('MINISTRY_OFFICER')")
    public ResponseEntity<ApiResponse<ProposalDetailResponse>> create(@Valid @RequestBody CreateProposalRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(service.create(req,SecurityUtils.getCurrentId())));
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<ProposalDetailResponse>> changeStatus(@PathVariable Long id, @Valid @RequestBody ChangeStatusRequest req){
        return ResponseEntity.ok(ApiResponse.ok(service.changeStatus(id,req,SecurityUtils.getCurrentId())));
    }
    @PatchMapping("/{id}/assign") @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProposalDetailResponse>> assign(@PathVariable Long id, @Valid @RequestBody AssignReviewerRequest req){
        return ResponseEntity.ok(ApiResponse.ok(service.assignReviewer(id,req,SecurityUtils.getCurrentId())));
    }
}
