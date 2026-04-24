package com.pn.service;
import com.pn.domain.entity.*;
import com.pn.dto.request.UpdateUserRequest;
import com.pn.dto.response.UserResponse;
import com.pn.exception.ResourceNotFoundException;
import com.pn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepo;
    public User getById(Long id){ return userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User",id)); }
    public UserResponse toResponse(User u){
        Set<String> roles = u.getRoles().stream().map(Role::getName).collect(Collectors.toSet());
        return new UserResponse(u.getId(),u.getUsername(),u.getEmail(),u.getFirstName(),u.getLastName(),u.getFullName(),u.getPhone(),u.getDesignation(),u.getDepartment(),u.getMinistry()!=null?u.getMinistry().getName():null,u.getIsActive(),u.getIsEmailVerified(),roles,u.getCreatedAt());
    }
    @Transactional(readOnly=true)
    public Page<UserResponse> getAll(Pageable pageable){ return userRepo.findAll(pageable).map(this::toResponse); }
    @Transactional(readOnly=true)
    public List<UserResponse> getReviewers(){ return userRepo.findAllReviewers().stream().map(this::toResponse).collect(Collectors.toList()); }
    @Transactional
    public UserResponse update(Long id, UpdateUserRequest req){
        User u = getById(id);
        if(req.firstName()!=null) u.setFirstName(req.firstName());
        if(req.lastName()!=null) u.setLastName(req.lastName());
        if(req.phone()!=null) u.setPhone(req.phone());
        if(req.designation()!=null) u.setDesignation(req.designation());
        if(req.department()!=null) u.setDepartment(req.department());
        return toResponse(userRepo.save(u));
    }
    @Transactional
    public void toggleActive(Long id){ User u=getById(id); u.setIsActive(!u.getIsActive()); userRepo.save(u); }
}
