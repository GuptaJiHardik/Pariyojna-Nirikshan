package com.pn.security;
import com.pn.domain.entity.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;
@Getter
public class UserPrincipal implements UserDetails {
    private final Long id;
    private final String username;
    private final String email;
    private final String password;
    private final boolean active;
    private final Instant accountLockedUntil;
    private final Collection<? extends GrantedAuthority> authorities;
    public UserPrincipal(User u){
        id=u.getId(); username=u.getUsername(); email=u.getEmail();
        password=u.getPasswordHash(); active=u.getIsActive(); accountLockedUntil=u.getAccountLockedUntil();
        authorities=u.getRoles().stream().map(r->new SimpleGrantedAuthority(r.getName())).collect(Collectors.toList());
    }
    @Override public Collection<? extends GrantedAuthority> getAuthorities(){return authorities;}
    @Override public String getPassword(){return password;}
    @Override public String getUsername(){return username;}
    @Override public boolean isAccountNonExpired(){return true;}
    @Override public boolean isCredentialsNonExpired(){return true;}
    @Override public boolean isEnabled(){return active;}
    @Override public boolean isAccountNonLocked(){return accountLockedUntil==null||accountLockedUntil.isBefore(Instant.now());}
}
