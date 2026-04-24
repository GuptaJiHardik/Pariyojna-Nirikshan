package com.pn.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.*;
import java.util.stream.Collectors;
@Component @Slf4j
public class JwtTokenProvider {
    @Value("${app.jwt.secret}") private String secret;
    @Value("${app.jwt.access-token-expiry-ms}") private long expiryMs;
    private SecretKey key(){
        byte[] b=secret.getBytes();
        if(b.length>=32) return Keys.hmacShaKeyFor(b);
        byte[] p=new byte[32]; System.arraycopy(b,0,p,0,Math.min(b.length,32)); return Keys.hmacShaKeyFor(p);
    }
    public String generateAccessToken(UserPrincipal u){
        return Jwts.builder().subject(u.getUsername())
            .claim("userId",u.getId())
            .claim("roles",u.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList()))
            .issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+expiryMs))
            .signWith(key()).compact();
    }
    public String getUsername(String t){return parse(t).getSubject();}
    public Long getUserId(String t){return parse(t).get("userId",Long.class);}
    public boolean validate(String t){
        try{parse(t);return true;}
        catch(JwtException|IllegalArgumentException e){log.warn("JWT invalid: {}",e.getMessage());return false;}
    }
    private Claims parse(String t){return Jwts.parser().verifyWith(key()).build().parseSignedClaims(t).getPayload();}
}
