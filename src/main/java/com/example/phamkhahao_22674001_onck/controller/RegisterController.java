package com.example.phamkhahao_22674001_onck.controller;

import com.example.phamkhahao_22674001_onck.entity.Role;
import com.example.phamkhahao_22674001_onck.entity.User;
import com.example.phamkhahao_22674001_onck.repository.RoleRepository;
import com.example.phamkhahao_22674001_onck.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Set;

@Controller
public class RegisterController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String fullName,
                           @RequestParam String role) {

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setFullName(fullName);
        user.setEnabled(true);

        Role selectedRole = roleRepository.findByName(role)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        user.setRoles(Set.of(selectedRole));

        userRepository.save(user);

        return "redirect:/login";
    }
}
