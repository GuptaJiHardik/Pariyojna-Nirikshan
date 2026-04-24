package com.pn.controller;
import com.pn.dto.request.UpdateUserRequest;
import com.pn.dto.response.*;
import com.pn.security.SecurityUtils;
import com.pn.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/users") @RequiredArgsConstructor
@SecurityRequirement(name="bearerAuth")
public class UserController {
    private final UserService service;
    @GetMapping @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PagedResponse<UserResponse>>> getAll(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size){
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.of(service.getAll(PageRequest.of(page,size)).map(r->r),service.getAll(PageRequest.of(page,size)).getContent())));
    }
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> me(){
        return ResponseEntity.ok(ApiResponse.ok(service.toResponse(service.getById(SecurityUtils.getCurrentId()))));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getById(@PathVariable Long id){
        return ResponseEntity.ok(ApiResponse.ok(service.toResponse(service.getById(id))));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> update(@PathVariable Long id, @RequestBody UpdateUserRequest req){
        return ResponseEntity.ok(ApiResponse.ok(service.update(id,req)));
    }
    @PutMapping("/{id}/toggle-active") @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> toggleActive(@PathVariable Long id){
        service.toggleActive(id); return ResponseEntity.ok(ApiResponse.ok("User status updated"));
    }
    @GetMapping("/reviewers")
    public ResponseEntity<ApiResponse<List<UserResponse>>> reviewers(){
        return ResponseEntity.ok(ApiResponse.ok(service.getReviewers()));
    }
}
