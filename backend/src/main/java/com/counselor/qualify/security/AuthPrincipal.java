package com.counselor.qualify.security;

import com.counselor.qualify.entity.Role;
import java.io.Serializable;

public class AuthPrincipal implements Serializable {

    private final Long id;
    private final String username;
    private final Role role;

    public AuthPrincipal(Long id, String username, Role role) {
        this.id = id;
        this.username = username;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }
}
