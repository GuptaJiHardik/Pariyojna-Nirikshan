package com.pn.service;
import com.pn.domain.entity.*;
import com.pn.domain.enums.AuditAction;
import com.pn.dto.request.*;
import com.pn.dto.response.AuthResponse;
import com.pn.exception.*;
import com.pn.security.CustomUserDetailsService;
import com.pn.repository.*;
import com.pn.security.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final MinistryRepository ministryRepo;
    private final JwtTokenProvider jwt;
    private final RefreshTokenService refreshTokenService;
    private final PasswordEncoder encoder;
    private final CustomUserDetailsService userDetailsService;
    private final AuditService audit;
    @Transactional
    public AuthResponse login(LoginRequest req){
        var auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.usernameOrEmail(),req.password()));
        UserPrincipal up = (UserPrincipal) auth.getPrincipal();
        userRepo.findById(up.getId()).ifPresent(u->{ u.setLastLoginAt(java.time.Instant.now()); userRepo.save(u); });
        String access = jwt.generateAccessToken(up);
        String refresh = refreshTokenService.create(up.getId()).getToken();
        audit.log(up.getId(),up.getUsername(),AuditAction.USER_LOGIN,"USER",up.getId());
        return buildAuth(up,access,refresh);
    }
    @Transactional
    public AuthResponse register(RegisterRequest req){
        if(userRepo.existsByUsername(req.username())) throw new BadRequestException("Username already taken");
        if(userRepo.existsByEmail(req.email())) throw new BadRequestException("Email already registered");
        Role role = roleRepo.findByName("ROLE_MINISTRY_OFFICER").orElseThrow(()->new BadRequestException("Default role not found"));
        Ministry ministry = req.ministryId()!=null ? ministryRepo.findById(req.ministryId()).orElse(null) : null;
        User u = User.builder().username(req.username()).email(req.email()).passwordHash(encoder.encode(req.password()))
            .firstName(req.firstName()).lastName(req.lastName()).phone(req.phone()).designation(req.designation())
            .department(req.department()).ministry(ministry).isEmailVerified(true).roles(new HashSet<>(Set.of(role))).build();
        u = userRepo.save(u);
        UserPrincipal up = new UserPrincipal(u);
        String access = jwt.generateAccessToken(up);
        String refresh = refreshTokenService.create(u.getId()).getToken();
        audit.log(u.getId(),u.getUsername(),AuditAction.USER_CREATED,"USER",u.getId());
        return buildAuth(up,access,refresh);
    }
    @Transactional
    public AuthResponse refresh(RefreshTokenRequest req){
        RefreshToken rt = refreshTokenService.verify(req.refreshToken());
        UserPrincipal up = (UserPrincipal) userDetailsService.loadUserByUsername(rt.getUser().getUsername());
        String access = jwt.generateAccessToken(up);
        return buildAuth(up,access,rt.getToken());
    }
    @Transactional
    public void logout(String refreshToken){ refreshTokenService.revoke(refreshToken); }
    private AuthResponse buildAuth(UserPrincipal up, String access, String refresh){
        List<String> roles = up.getAuthorities().stream().map(a->a.getAuthority()).collect(Collectors.toList());
        User u = userRepo.findById(up.getId()).orElseThrow();
        return new AuthResponse(access,refresh,"Bearer",up.getId(),up.getUsername(),up.getEmail(),u.getFullName(),roles);
    }
}
