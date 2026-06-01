package com.course.registration.controller;

import com.course.registration.dto.CourseRequest;
import com.course.registration.model.Course;
import com.course.registration.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AdminController {

    private final CourseService courseService;

    public AdminController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/admin/courses")
    public String adminCourses(Model model) {
        return loadAdminCoursesPage(model, new CourseRequest(), null);
    }

    @GetMapping("/admin/courses/{id}/edit")
    public String editCourse(@PathVariable Long id, Model model) {
        Course course = courseService.findById(id);
        CourseRequest request = new CourseRequest();
        request.setTitle(course.getTitle());
        request.setCategory(course.getCategory());
        request.setDescription(course.getDescription());
        return loadAdminCoursesPage(model, request, id);
    }

    @PostMapping("/admin/courses")
    public String addCourse(@Valid @ModelAttribute("courseRequest") CourseRequest request,
                            BindingResult bindingResult,
                            Model model) {
        if (bindingResult.hasErrors()) {
            return loadAdminCoursesPage(model, request, null);
        }

        courseService.addCourse(request);
        return "redirect:/admin/courses?added";
    }

    @PostMapping("/admin/courses/{id}/update")
    public String updateCourse(@PathVariable Long id,
                               @Valid @ModelAttribute("courseRequest") CourseRequest request,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            return loadAdminCoursesPage(model, request, id);
        }

        courseService.updateCourse(id, request);
        return "redirect:/admin/courses?updated";
    }

    @PostMapping("/admin/courses/{id}/delete")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/courses?deleted";
    }

    private String loadAdminCoursesPage(Model model, CourseRequest request, Long editingCourseId) {
        model.addAttribute("courseRequest", request);
        model.addAttribute("editingCourseId", editingCourseId);
        model.addAttribute("courses", courseService.findAll());
        return "admin-courses";
    }
}
