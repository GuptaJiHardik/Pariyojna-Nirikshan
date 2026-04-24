package com.pn.repository;
import com.pn.domain.entity.ProposalStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProposalStatusHistoryRepository extends JpaRepository<ProposalStatusHistory,Long> {
    List<ProposalStatusHistory> findByProposalIdOrderByChangedAtDesc(Long proposalId);
}
