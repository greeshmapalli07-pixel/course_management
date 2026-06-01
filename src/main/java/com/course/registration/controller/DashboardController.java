package com.course.registration.controller;

import com.course.registration.dto.ProfileUpdateRequest;
import com.course.registration.model.User;
import com.course.registration.service.EnrollmentService;
import com.course.registration.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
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
        model.addAttribute("student", user);
        model.addAttribute("enrollments", enrollmentService.findByUser(user));
        model.addAttribute("totalEnrollments", enrollmentService.countByUser(user.getId()));
        model.addAttribute("completedCourses", enrollmentService.countCompletedByUser(user.getId()));
        return "dashboard";
    }

    @GetMapping("/profile")
    public String profile(Authentication authentication, Model model) {
        User user = userService.findByEmail(authentication.getName());
        if (!model.containsAttribute("profileUpdateRequest")) {
            ProfileUpdateRequest request = new ProfileUpdateRequest();
            request.setFullName(user.getFullName());
            request.setEmail(user.getEmail());
            request.setPhoneNumber(user.getPhoneNumber());
            request.setDepartment(user.getDepartment());
            model.addAttribute("profileUpdateRequest", request);
        }
        model.addAttribute("student", user);
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@Valid @ModelAttribute("profileUpdateRequest") ProfileUpdateRequest request,
                                BindingResult bindingResult,
                                Authentication authentication,
                                Model model) {
        User user = userService.findByEmail(authentication.getName());

        if (bindingResult.hasErrors()) {
            model.addAttribute("student", user);
            return "profile";
        }

        userService.updateStudentProfile(user.getId(), request);
        return "redirect:/profile?updated";
    }

    @PostMapping("/dashboard/enrollments/{id}/complete")
    public String completeCourse(@PathVariable Long id, Authentication authentication) {
        User user = userService.findByEmail(authentication.getName());
        enrollmentService.markCompleted(id, user.getId());
        return "redirect:/dashboard?completed";
    }

    @PostMapping("/dashboard/enrollments/{id}/remove")
    public String removeCourse(@PathVariable Long id, Authentication authentication) {
        User user = userService.findByEmail(authentication.getName());
        enrollmentService.removeEnrollment(id, user.getId());
        return "redirect:/dashboard?removed";
    }
}
