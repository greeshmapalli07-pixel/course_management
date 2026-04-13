package com.course.registration.service;

import com.course.registration.dto.CourseRequest;
import com.course.registration.model.Course;
import com.course.registration.repository.CourseRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final EnrollmentService enrollmentService;

    public CourseService(CourseRepository courseRepository, EnrollmentService enrollmentService) {
        this.courseRepository = courseRepository;
        this.enrollmentService = enrollmentService;
    }

    public List<Course> searchCourses(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return courseRepository.findAll();
        }
        return courseRepository.findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword);
    }

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @SuppressWarnings("null")
    public Course findById(Long id) {
        return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public Course addCourse(CourseRequest request) {
        Course course = new Course();
        applyRequest(course, request);
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, CourseRequest request) {
        Course course = findById(id);
        applyRequest(course, request);
        return courseRepository.save(course);
    }

    private void applyRequest(Course course, CourseRequest request) {
        course.setTitle(request.getTitle());
        course.setCategory(request.getCategory());
        course.setDescription(request.getDescription());
    }

    @SuppressWarnings("null")
    public void deleteCourse(Long id) {
        enrollmentService.deleteByCourseId(id);
        courseRepository.deleteById(id);
    }
}
