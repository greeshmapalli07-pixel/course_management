package com.course.registration.controller;

import com.course.registration.dto.RegistrationRequest;
import com.course.registration.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        if (!model.containsAttribute("registrationRequest")) {
            model.addAttribute("registrationRequest", new RegistrationRequest());
        }
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registrationRequest") RegistrationRequest request,
                           BindingResult bindingResult,
                           Model model) {
        if (userService.emailExists(request.getEmail())) {
            bindingResult.rejectValue("email", "duplicate", "Email already registered.");
        }

        String secret = request.getSecretKey();
        if (secret != null && !secret.isEmpty() && !"COURSE_REGISTRATION_ADMIN".equals(secret)) {
            bindingResult.rejectValue("secretKey", "invalid", "Invalid Admin Secret Key.");
        }

        if (bindingResult.hasErrors()) {
            return "register";
        }

        userService.registerUser(request);
        model.addAttribute("successMessage", "Registration successful. Please login.");
        model.addAttribute("registrationRequest", new RegistrationRequest());
        return "register";
    }

    @GetMapping("/login")
    public String showLoginPage(Authentication authentication) {
        if (authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken)) {
            return "redirect:/";
        }
        return "login";
    }
}
