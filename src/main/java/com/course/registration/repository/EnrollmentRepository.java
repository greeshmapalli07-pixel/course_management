package com.course.registration.repository;

import com.course.registration.model.Enrollment;
import com.course.registration.model.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByUser(User user);
    boolean existsByUserIdAndCourseId(Long userId, Long courseId);
    Optional<Enrollment> findByIdAndUserId(Long id, Long userId);
    @Transactional
    void deleteByCourseId(Long courseId);
}
