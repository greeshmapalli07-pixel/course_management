package com.course.registration.controller;

import com.course.registration.model.Role;
import com.course.registration.model.User;
import com.course.registration.service.CourseService;
import com.course.registration.service.EnrollmentService;
import com.course.registration.service.UserService;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final CourseService courseService;
    private final UserService userService;
    private final EnrollmentService enrollmentService;

    public HomeController(CourseService courseService, UserService userService, EnrollmentService enrollmentService) {
        this.courseService = courseService;
        this.userService = userService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String keyword,
                       Authentication authentication,
                       Model model) {
        User user = userService.findByEmail(authentication.getName());

        if (user.getRole() == Role.ADMIN) {
            return "redirect:/admin/courses";
        }

        List<com.course.registration.model.Course> courses = courseService.searchCourses(keyword);
        Map<Long, Boolean> enrollmentMap = courses.stream()
                .collect(Collectors.toMap(
                        com.course.registration.model.Course::getId,
                        course -> enrollmentService.isEnrolled(user.getId(), course.getId())
                ));

        model.addAttribute("courses", courses);
        model.addAttribute("keyword", keyword);
        model.addAttribute("enrollmentMap", enrollmentMap);
        model.addAttribute("userEmail", user.getEmail());
        return "home";
    }

    @PostMapping("/enroll")
    public String enroll(@RequestParam Long courseId, Authentication authentication) {
        User user = userService.findByEmail(authentication.getName());
        enrollmentService.enroll(user, courseService.findById(courseId));
        return "redirect:/dashboard?enrolled";
    }
}
