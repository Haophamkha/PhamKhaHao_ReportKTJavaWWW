package com.example.phamkhahao_22674001_onck.controller;

import com.example.phamkhahao_22674001_onck.entity.Role;
import com.example.phamkhahao_22674001_onck.entity.User;
import com.example.phamkhahao_22674001_onck.repository.RoleRepository;
import com.example.phamkhahao_22674001_onck.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Set;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin/user-list";
    }

    @GetMapping("/toggle-role/{id}")
    public String toggleRole(@PathVariable Long id) {

        User user = userRepository.findById(id).orElseThrow();

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("ROLE_ADMIN not found"));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("ROLE_USER not found"));

        if (user.getRoles().contains(adminRole)) {
            user.setRoles(Set.of(userRole));
        } else {
            user.setRoles(Set.of(adminRole));
        }

        userRepository.save(user);

        return "redirect:/admin/users";
    }
}
