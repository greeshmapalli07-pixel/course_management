package com.course.registration.config;

import com.course.registration.model.Course;
import com.course.registration.model.Role;
import com.course.registration.model.User;
import com.course.registration.repository.CourseRepository;
import com.course.registration.repository.UserRepository;
import java.util.Arrays;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           CourseRepository courseRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByEmail("admin@cms.com").isEmpty()) {
            User admin = new User();
            admin.setEmail("admin@cms.com");
            admin.setFullName("System Administrator");
            admin.setPhoneNumber("9999999999");
            admin.setDepartment("Administration");
            admin.setPassword(passwordEncoder.encode("Admin@123"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);
        }

        if (courseRepository.count() == 0) {
            courseRepository.saveAll(Arrays.asList(
                    buildCourse("Java Fundamentals", "Programming", "Learn Java basics, OOP, and problem solving."),
                    buildCourse("Spring Boot Mastery", "Backend", "Build REST APIs and secure Java web applications."),
                    buildCourse("Database Design", "Database", "Understand SQL, normalization, and schema design."),
                    buildCourse("Frontend Essentials", "UI", "Create responsive pages with HTML, CSS, and JavaScript.")
            ));
        }
    }

    private Course buildCourse(String title, String category, String description) {
        Course course = new Course();
        course.setTitle(title);
        course.setCategory(category);
        course.setDescription(description);
        return course;
    }
}
