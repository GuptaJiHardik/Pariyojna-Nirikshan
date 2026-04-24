package com.pn.repository;
import com.pn.domain.entity.Ministry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MinistryRepository extends JpaRepository<Ministry,Long> {
    List<Ministry> findByIsActiveTrue();
    boolean existsByCode(String code);
}
