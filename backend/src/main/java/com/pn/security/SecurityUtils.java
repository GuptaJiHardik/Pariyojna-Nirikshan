package com.pn.security;
import org.springframework.security.core.context.SecurityContextHolder;
public class SecurityUtils {
    public static UserPrincipal getCurrent(){
        var a=SecurityContextHolder.getContext().getAuthentication();
        if(a!=null&&a.getPrincipal() instanceof UserPrincipal p) return p;
        throw new IllegalStateException("No authenticated user");
    }
    public static Long getCurrentId(){return getCurrent().getId();}
    public static boolean isAdmin(){return hasRole("ROLE_ADMIN");}
    public static boolean isReviewer(){return hasRole("ROLE_REVIEWER");}
    public static boolean isOfficer(){return hasRole("ROLE_MINISTRY_OFFICER");}
    public static boolean hasRole(String r){return getCurrent().getAuthorities().stream().anyMatch(a->a.getAuthority().equals(r));}
}
