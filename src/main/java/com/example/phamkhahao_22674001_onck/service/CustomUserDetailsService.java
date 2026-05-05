package com.example.phamkhahao_22674001_onck.service;

import com.example.phamkhahao_22674001_onck.repository.UserRepository;
import com.example.phamkhahao_22674001_onck.entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repo;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        System.out.println("🔐 LOGIN ATTEMPT: " + username);

        User user = repo.findByUsername(username)
                .orElseThrow(() -> {
                    System.out.println("❌ USER NOT FOUND: " + username);
                    return new UsernameNotFoundException("Not found");
                });

        System.out.println("✅ FOUND USER: " + user.getUsername());

        System.out.println("🔐 INPUT USERNAME: " + username);
        System.out.println("🔑 DB PASSWORD: " + user.getPassword());

        System.out.println("🧪 MATCH PASSWORD: " +
                new BCryptPasswordEncoder().matches("123456", user.getPassword())
        );

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getRoles().stream()
                        .map(r -> new SimpleGrantedAuthority(r.getName()))
                        .toList()
        );
    }}
