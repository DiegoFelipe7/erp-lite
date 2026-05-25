package com.sofka.erplite.infrastructure.adapter.security.service;

import com.sofka.erplite.infrastructure.adapter.security.repository.InMemoryUserCredentialsProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailService implements UserDetailsService {

    private final InMemoryUserCredentialsProvider inMemoryUserCredentialsProvider;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        return this.inMemoryUserCredentialsProvider.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
