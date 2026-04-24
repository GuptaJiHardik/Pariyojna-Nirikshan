package com.pn.security;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Component @RequiredArgsConstructor @Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtTokenProvider tokenProvider;
    private final CustomUserDetailsService userDetailsService;
    @Override protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws ServletException, IOException {
        try {
            String jwt=getToken(req);
            if(StringUtils.hasText(jwt)&&tokenProvider.validate(jwt)){
                UserDetails ud=userDetailsService.loadUserByUsername(tokenProvider.getUsername(jwt));
                var auth=new UsernamePasswordAuthenticationToken(ud,null,ud.getAuthorities());
                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        } catch(Exception e){log.error("Auth filter error",e);}
        chain.doFilter(req,res);
    }
    private String getToken(HttpServletRequest req){
        String h=req.getHeader("Authorization");
        return (StringUtils.hasText(h)&&h.startsWith("Bearer ")) ? h.substring(7) : null;
    }
}
