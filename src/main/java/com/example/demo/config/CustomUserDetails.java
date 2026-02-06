package com.example.demo.config;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

//@Component
public class CustomUserDetails implements UserDetails {

    private String username;

    private String password;

    private List<SimpleGrantedAuthority> roles;

    public CustomUserDetails(String username, String password, String roles) {
        this.username = username;
        this.password = password;
        this.roles = Arrays.stream(roles.split(","))
                .map(String::trim)
                .map(role -> "ROLE_" + role)
                .map(SimpleGrantedAuthority::new)
                .toList();
/*        List allroles = Arrays.stream(roles.spliterator(","))
                .map(role -> "ROLE_"+role)
                .map(SimpleGrantedAuthority::new)
                .toList();
        this.roles = allroles;*/


/*        List<SimpleGrantedAuthority> allRoles =
                Arrays.stream(roles.split(","))
                        .map(role -> "ROLE_" + role)
                        .map(SimpleGrantedAuthority::new)
                        .toList();
        */
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}

