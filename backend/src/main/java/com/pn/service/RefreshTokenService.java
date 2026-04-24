package com.pn.service;
import com.pn.domain.entity.*;
import com.pn.exception.BadRequestException;
import com.pn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.UUID;
@Service @RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository repo;
    private final UserRepository userRepo;
    @Value("${app.jwt.refresh-token-expiry-ms}") private long expiryMs;
    @Transactional
    public RefreshToken create(Long userId){
        repo.deleteByUserId(userId);
        User user = userRepo.findById(userId).orElseThrow();
        RefreshToken t = RefreshToken.builder().token(UUID.randomUUID().toString()).user(user)
            .expiryDate(Instant.now().plusMillis(expiryMs)).build();
        return repo.save(t);
    }
    @Transactional(readOnly=true)
    public RefreshToken verify(String token){
        RefreshToken t = repo.findByToken(token).orElseThrow(()->new BadRequestException("Refresh token not found"));
        if(t.getIsRevoked()||t.isExpired()){
            repo.delete(t); throw new BadRequestException("Refresh token expired or revoked. Please login again.");
        }
        return t;
    }
    @Transactional public void revoke(String token){ repo.findByToken(token).ifPresent(t->{ t.setIsRevoked(true); repo.save(t); }); }
    @Transactional public void revokeAll(Long userId){ repo.deleteByUserId(userId); }
}
