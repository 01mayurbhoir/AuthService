package com.example.authservice.service;

import com.example.authservice.entities.UserInfo;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import com.example.authservice.entities.UserRole;
public class CustomUserDetails extends UserInfo implements UserDetails {


    private String username;
    private String password;

    Collection<? extends GrantedAuthority>  authorities;
    public CustomUserDetails(UserInfo byUsername){
        this.username=byUsername.getUsername();
        this.password=byUsername.getPassword();
        List<GrantedAuthority> auths =new ArrayList<>();
        for(UserRole role : byUsername.getRoles()){
            auths.add(new SimpleGrantedAuthority(role.getName().toUpperCase()));
        }
        this.authorities=auths;
    }


    public Collection<? extends GrantedAuthority> getAuthorities(){return authorities;}


    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }
}

