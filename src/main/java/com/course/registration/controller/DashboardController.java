package com.course.registration.controller;

import com.course.registration.model.User;
import com.course.registration.service.EnrollmentService;
import com.course.registration.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class DashboardController {

    private final EnrollmentService enrollmentService;
    private final UserService userService;

    public DashboardController(EnrollmentService enrollmentService, UserService userService) {
        this.enrollmentService = enrollmentService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User user = userService.findByEmail(authentication.getName());
        model.addAttribute("userEmail", user.getEmail());
        model.addAttribute("enrollments", enrollmentService.findByUser(user));
        return "dashboard";
    }

    @PostMapping("/dashboard/enrollments/{id}/complete")
    public String completeCourse(@PathVariable Long id, Authentication authentication) {
        User user = userService.findByEmail(authentication.getName());
        enrollmentService.markCompleted(id, user.getId());
        return "redirect:/dashboard?completed";
    }
}
