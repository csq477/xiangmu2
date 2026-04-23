package com.counselor.qualify.security;

import com.counselor.qualify.entity.Role;
import com.counselor.qualify.error.ApiException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class SecurityUtils {

    private SecurityUtils() {}

    public static AuthPrincipal requireAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof AuthPrincipal p)) {
            throw ApiException.unauthorized("未登录或登录已失效");
        }
        return p;
    }

    public static void requireRole(Role role) {
        AuthPrincipal p = requireAuth();
        if (p.getRole() != role) {
            throw ApiException.forbidden("需要角色: " + role);
        }
    }
}
