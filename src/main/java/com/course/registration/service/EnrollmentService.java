package com.course.registration.service;

import com.course.registration.model.Course;
import com.course.registration.model.Enrollment;
import com.course.registration.model.User;
import com.course.registration.repository.EnrollmentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public boolean isEnrolled(Long userId, Long courseId) {
        return enrollmentRepository.existsByUserIdAndCourseId(userId, courseId);
    }

    public void enroll(User user, Course course) {
        if (isEnrolled(user.getId(), course.getId())) {
            return;
        }
        Enrollment enrollment = new Enrollment();
        enrollment.setUser(user);
        enrollment.setCourse(course);
        enrollment.setCompleted(false);
        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> findByUser(User user) {
        return enrollmentRepository.findByUser(user);
    }

    public long countByUser(Long userId) {
        return enrollmentRepository.countByUserId(userId);
    }

    public long countCompletedByUser(Long userId) {
        return enrollmentRepository.countByUserIdAndCompletedTrue(userId);
    }

    public void deleteByCourseId(Long courseId) {
        enrollmentRepository.deleteByCourseId(courseId);
    }

    public void markCompleted(Long enrollmentId, Long userId) {
        Enrollment enrollment = enrollmentRepository.findByIdAndUserId(enrollmentId, userId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollment.setCompleted(true);
        enrollmentRepository.save(enrollment);
    }

    public void removeEnrollment(Long enrollmentId, Long userId) {
        enrollmentRepository.deleteByIdAndUserId(enrollmentId, userId);
    }
}
