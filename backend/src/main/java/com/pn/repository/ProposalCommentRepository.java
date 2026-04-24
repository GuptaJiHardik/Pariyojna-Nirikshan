package com.pn.repository;
import com.pn.domain.entity.ProposalComment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProposalCommentRepository extends JpaRepository<ProposalComment,Long> {
    List<ProposalComment> findByProposalIdAndParentIsNullAndIsDeletedFalseOrderByCreatedAtAsc(Long proposalId);
}
