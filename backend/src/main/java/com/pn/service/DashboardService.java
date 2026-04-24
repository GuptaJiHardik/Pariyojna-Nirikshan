package com.pn.service;
import com.pn.domain.enums.ProposalStatus;
import com.pn.dto.response.*;
import com.pn.repository.ProposalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor
public class DashboardService {
    private final ProposalRepository repo;
    private final ProposalService proposalService;
    @Transactional(readOnly=true)
    public DashboardStatsResponse getStats(){
        long total=repo.count(), overdue=repo.countByIsOverdueTrue();
        long draft=repo.countByCurrentStatus(ProposalStatus.DRAFT);
        long submitted=repo.countByCurrentStatus(ProposalStatus.SUBMITTED);
        long received=repo.countByCurrentStatus(ProposalStatus.RECEIVED);
        long under=repo.countByCurrentStatus(ProposalStatus.UNDER_REVIEW);
        long needs=repo.countByCurrentStatus(ProposalStatus.NEEDS_CLARIFICATION);
        long approved=repo.countByCurrentStatus(ProposalStatus.APPROVED);
        long rejected=repo.countByCurrentStatus(ProposalStatus.REJECTED);
        long completed=repo.countByCurrentStatus(ProposalStatus.COMPLETED);
        long withdrawn=repo.countByCurrentStatus(ProposalStatus.WITHDRAWN);
        List<Map<String,Object>> statusChart = repo.countByStatus().stream().map(r->{ Map<String,Object> m=new LinkedHashMap<>(); m.put("status",r[0]); m.put("count",r[1]); return m; }).collect(Collectors.toList());
        List<Map<String,Object>> ministryChart = repo.countByMinistry().stream().map(r->{ Map<String,Object> m=new LinkedHashMap<>(); m.put("ministry",r[0]); m.put("count",r[1]); return m; }).collect(Collectors.toList());
        List<Map<String,Object>> priorityChart = repo.countByPriority().stream().map(r->{ Map<String,Object> m=new LinkedHashMap<>(); m.put("priority",r[0]); m.put("count",r[1]); return m; }).collect(Collectors.toList());
        var recent = repo.findAll(PageRequest.of(0,10,org.springframework.data.domain.Sort.by("createdAt").descending())).getContent().stream().map(proposalService::toSummary).collect(Collectors.toList());
        return new DashboardStatsResponse(total,draft,submitted,received,under,needs,approved,rejected,completed,withdrawn,overdue,statusChart,ministryChart,priorityChart,List.of(),recent);
    }
    @Transactional(readOnly=true)
    public List<ProposalSummaryResponse> getOverdue(){ return repo.findOverdue(LocalDate.now()).stream().map(proposalService::toSummary).collect(Collectors.toList()); }
}
