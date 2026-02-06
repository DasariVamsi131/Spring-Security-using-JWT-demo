package com.example.jwtdemo.security;

import com.example.jwtdemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service // Marks this class as a Spring service
@RequiredArgsConstructor // Constructor injection for final fields
public class CustomUserDetailsService implements UserDetailsService {

    // Repository used to fetch user data from database
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // Fetch user from DB using username
        var user = userRepository.findByUsername(username)
                // Throw exception if user not found
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        // Convert application User entity to Spring Security UserDetails
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                // Password must already be encrypted
                .password(user.getPassword())
                // Assign role to Spring Security (ROLE_ prefix added automatically)
                .roles(user.getRole())
                .build();
    }
}
