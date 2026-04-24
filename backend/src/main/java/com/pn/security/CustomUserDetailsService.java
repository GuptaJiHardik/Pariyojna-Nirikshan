package com.pn.security;
import com.pn.exception.ResourceNotFoundException;
import com.pn.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service @RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    @Override @Transactional(readOnly=true)
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return new UserPrincipal(userRepository.findByUsernameOrEmail(login,login)
            .orElseThrow(()->new UsernameNotFoundException("User not found: "+login)));
    }
    @Transactional(readOnly=true)
    public UserDetails loadUserById(Long id){
        return new UserPrincipal(userRepository.findById(id)
            .orElseThrow(()->new ResourceNotFoundException("User","id",id)));
    }
}
