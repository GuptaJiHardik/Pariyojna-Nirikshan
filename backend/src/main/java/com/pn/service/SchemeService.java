package com.pn.service;
import com.pn.domain.entity.*;
import com.pn.dto.request.CreateSchemeRequest;
import com.pn.dto.response.SchemeResponse;
import com.pn.exception.ResourceNotFoundException;
import com.pn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor
public class SchemeService {
    private final SchemeRepository repo;
    private final MinistryRepository ministryRepo;
    public SchemeResponse toResponse(Scheme s){ return new SchemeResponse(s.getId(),s.getCode(),s.getName(),s.getDescription(),s.getBudgetAllocated(),s.getStartDate(),s.getEndDate(),s.getMinistry()!=null?s.getMinistry().getId():null,s.getMinistry()!=null?s.getMinistry().getName():null,s.getIsActive()); }
    @Transactional(readOnly=true) public List<SchemeResponse> getAll(){ return repo.findByIsActiveTrue().stream().map(this::toResponse).collect(Collectors.toList()); }
    @Transactional(readOnly=true) public List<SchemeResponse> getByMinistry(Long mid){ return repo.findByMinistryIdAndIsActiveTrue(mid).stream().map(this::toResponse).collect(Collectors.toList()); }
    @Transactional
    public SchemeResponse create(CreateSchemeRequest req){
        Ministry m = req.ministryId()!=null ? ministryRepo.findById(req.ministryId()).orElse(null) : null;
        Scheme s = Scheme.builder().code(req.code()).name(req.name()).description(req.description()).budgetAllocated(req.budgetAllocated()).startDate(req.startDate()).endDate(req.endDate()).ministry(m).build();
        return toResponse(repo.save(s));
    }
}
