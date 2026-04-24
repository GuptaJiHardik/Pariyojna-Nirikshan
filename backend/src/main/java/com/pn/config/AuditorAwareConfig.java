package com.pn.config;
import com.pn.security.UserPrincipal;
import org.springframework.context.annotation.*;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.Optional;
@Configuration
public class AuditorAwareConfig {
    @Bean public AuditorAware<String> auditorAware(){
        return ()->{
            var a=SecurityContextHolder.getContext().getAuthentication();
            if(a==null||!a.isAuthenticated()) return Optional.of("system");
            if(a.getPrincipal() instanceof UserPrincipal p) return Optional.of(p.getUsername());
            return Optional.of("system");
        };
    }
}
