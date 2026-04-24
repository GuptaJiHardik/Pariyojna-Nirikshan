package com.pn.repository;
import com.pn.domain.entity.Scheme;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SchemeRepository extends JpaRepository<Scheme,Long> {
    List<Scheme> findByIsActiveTrue();
    List<Scheme> findByMinistryIdAndIsActiveTrue(Long ministryId);
}
