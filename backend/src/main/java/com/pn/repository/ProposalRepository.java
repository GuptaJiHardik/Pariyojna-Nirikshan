package com.pn.repository;
import com.pn.domain.entity.Proposal;
import com.pn.domain.enums.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
public interface ProposalRepository extends JpaRepository<Proposal,Long> {
    @Query("SELECT p FROM Proposal p WHERE" +
        " (:status IS NULL OR p.currentStatus=:status) AND" +
        " (:ministryId IS NULL OR p.submittingMinistry.id=:ministryId) AND" +
        " (:schemeId IS NULL OR p.scheme.id=:schemeId) AND" +
        " (:search IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%',:search,'%'))" +
        "  OR LOWER(p.proposalNumber) LIKE LOWER(CONCAT('%',:search,'%')))")
    Page<Proposal> search(@Param("status") ProposalStatus status, @Param("ministryId") Long ministryId,
        @Param("schemeId") Long schemeId, @Param("search") String search, Pageable pageable);
    Page<Proposal> findBySubmittedById(Long userId, Pageable pageable);
    Page<Proposal> findByAssignedReviewerId(Long reviewerId, Pageable pageable);
    @Query("SELECT p.currentStatus,COUNT(p) FROM Proposal p GROUP BY p.currentStatus")
    List<Object[]> countByStatus();
    @Query("SELECT m.name,COUNT(p) FROM Proposal p JOIN p.submittingMinistry m GROUP BY m.name ORDER BY COUNT(p) DESC")
    List<Object[]> countByMinistry();
    @Query("SELECT p.priority,COUNT(p) FROM Proposal p GROUP BY p.priority")
    List<Object[]> countByPriority();
    @Query("SELECT p FROM Proposal p WHERE p.deadlineDate < :today AND p.currentStatus NOT IN ('APPROVED','REJECTED','COMPLETED','WITHDRAWN')")
    List<Proposal> findOverdue(@Param("today") LocalDate today);
    @Query("SELECT p FROM Proposal p WHERE p.deadlineDate=:date AND p.currentStatus NOT IN ('APPROVED','REJECTED','COMPLETED','WITHDRAWN')")
    List<Proposal> findByDeadlineDate(@Param("date") LocalDate date);
    long countByCurrentStatus(ProposalStatus status);
    long countByIsOverdueTrue();
}
