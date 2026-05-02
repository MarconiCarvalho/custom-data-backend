package com.finances.table.services;

import com.finances.table.models.user.UserDetailsImpl;
import com.finances.table.models.user.UserModel;
import com.finances.table.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService {


    private final UserRepository repository;

    public UserDetailsImpl loadUserByUsername(String email){
        UserModel user = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("email nor found"));

        return new UserDetailsImpl(user);
    }
}
