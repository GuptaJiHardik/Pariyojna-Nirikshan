package com.pn.dto.response;
import java.util.List;
public record AuthResponse(String accessToken, String refreshToken, String tokenType, Long userId, String username, String email, String fullName, List<String> roles) {
    public AuthResponse{ if(tokenType==null) tokenType="Bearer"; }
}
