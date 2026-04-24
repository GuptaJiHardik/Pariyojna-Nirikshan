package com.pn.repository;
import com.pn.domain.entity.RefreshToken;
import org.springframework.data.jpa.repository.*;
import java.util.Optional;
public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long> {
    Optional<RefreshToken> findByToken(String token);
    @Modifying void deleteByUserId(Long userId);
}
