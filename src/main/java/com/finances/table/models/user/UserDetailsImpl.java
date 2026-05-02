package com.finances.table.models.user;

import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;

@AllArgsConstructor
public class UserDetailsImpl {

    private final UserModel user;

    public UserDetailsImpl(UserModel user, UserModel user1){

        this.user = user;
    }

    public UserModel getUser(){
        return user;
    }

    public Collection<? extends GrantedAuthority> getAuthorities(){
        return List.of(new SimpleGrantedAuthority(user.getRole().name()));
    }

    public String getPassword(){
        return user.getEmail();
    }

    public String getUsername(){
        return user.getEmail();
    }
}
