package com.pn.service;
import com.pn.domain.entity.Ministry;
import com.pn.dto.request.CreateMinistryRequest;
import com.pn.dto.response.MinistryResponse;
import com.pn.exception.*;
import com.pn.repository.MinistryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor
public class MinistryService {
    private final MinistryRepository repo;
    public MinistryResponse toResponse(Ministry m){ return new MinistryResponse(m.getId(),m.getCode(),m.getName(),m.getDescription(),m.getHeadName(),m.getAddress(),m.getIsActive(),m.getCreatedAt()); }
    @Transactional(readOnly=true)
    public List<MinistryResponse> getAll(){ return repo.findByIsActiveTrue().stream().map(this::toResponse).collect(Collectors.toList()); }
    @Transactional(readOnly=true)
    public MinistryResponse getById(Long id){ return toResponse(repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Ministry",id))); }
    @Transactional
    public MinistryResponse create(CreateMinistryRequest req){
        if(repo.existsByCode(req.code())) throw new BadRequestException("Ministry code already exists: "+req.code());
        Ministry m = Ministry.builder().code(req.code()).name(req.name()).description(req.description()).headName(req.headName()).address(req.address()).build();
        return toResponse(repo.save(m));
    }
    @Transactional
    public MinistryResponse update(Long id, CreateMinistryRequest req){
        Ministry m = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Ministry",id));
        m.setName(req.name()); m.setDescription(req.description()); m.setHeadName(req.headName()); m.setAddress(req.address());
        return toResponse(repo.save(m));
    }
    @Transactional public void deactivate(Long id){ Ministry m=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Ministry",id)); m.setIsActive(false); repo.save(m); }
}
