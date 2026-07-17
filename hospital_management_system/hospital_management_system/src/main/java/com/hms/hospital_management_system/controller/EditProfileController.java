package com.hms.hospital_management_system.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hms.hospital_management_system.entity.User;
import com.hms.hospital_management_system.repository.UserRepository;

@Controller
public class EditProfileController {

    private final UserRepository userRepository;

    public EditProfileController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/profile/edit")
    public String editProfile(Model model, Principal principal) {

        User user = userRepository
                .findByUsername(principal.getName())
                .orElse(null);

        model.addAttribute("user", user);

        return "edit-profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(

            @RequestParam String fullName,

            @RequestParam String email,

            @RequestParam String phone,

            @RequestParam String address,

            Principal principal) {

        User user = userRepository
                .findByUsername(principal.getName())
                .orElse(null);

        if (user != null) {

            user.setFullName(fullName);

            user.setEmail(email);

            user.setPhone(phone);

            user.setAddress(address);

            userRepository.save(user);

        }

        return "redirect:/profile";
    }

}