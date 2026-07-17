package com.hms.hospital_management_system.controller;

import java.security.Principal;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hms.hospital_management_system.entity.User;
import com.hms.hospital_management_system.repository.UserRepository;

@Controller
public class ChangePasswordController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ChangePasswordController(UserRepository userRepository,
                                    PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/change-password")
    public String changePasswordPage() {

        return "change-password";
    }

    @PostMapping("/change-password")
    public String changePassword(

            Principal principal,

            @RequestParam String oldPassword,

            @RequestParam String newPassword,

            @RequestParam String confirmPassword,

            Model model) {

        User user = userRepository
                .findByUsername(principal.getName())
                .orElseThrow();

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {

            model.addAttribute("error", "Current password is incorrect.");

            return "change-password";
        }

        if (!newPassword.equals(confirmPassword)) {

            model.addAttribute("error", "Passwords do not match.");

            return "change-password";
        }

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);

        model.addAttribute("success", "Password updated successfully.");

        return "change-password";
    }

}