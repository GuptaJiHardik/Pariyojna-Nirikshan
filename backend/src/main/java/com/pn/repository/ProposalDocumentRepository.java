package com.pn.repository;
import com.pn.domain.entity.ProposalDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProposalDocumentRepository extends JpaRepository<ProposalDocument,Long> {
    List<ProposalDocument> findByProposalIdAndIsActiveTrueOrderByUploadedAtDesc(Long proposalId);
}
