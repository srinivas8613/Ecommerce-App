package com.example.Ecommerce.config;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.Ecommerce.models.UserInfo;

public class UserInfoUserDetails implements UserDetails {
    // Implement the methods of UserDetails interface here

    private UserInfo userInfo;

    public UserInfo getUserInfo() {
        return userInfo;
    }

    private String name;
    private String password;
    private List<GrantedAuthority> authorities;

    public UserInfoUserDetails(UserInfo userInfo) {
        this.userInfo = userInfo;
        this.name = userInfo.getUsername();
        this.password = userInfo.getPassword();
        this.authorities = Arrays.stream(userInfo.getRole().split(","))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Return user authorities
        return authorities;
    }

    @Override
    public String getPassword() {
        // Return user password
        return password;
    }

    @Override
    public String getUsername() {
        // Return username
        return name;
    }

    @Override
    public boolean isAccountNonExpired() {
        // Return account non-expired status
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // Return account non-locked status
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        // Return credentials non-expired status
        return true;
    }

    @Override
    public boolean isEnabled() {
        // Return enabled status
        return true;
    }

    public Integer getUserId() {
        return userInfo.getUserId();
    }

}
