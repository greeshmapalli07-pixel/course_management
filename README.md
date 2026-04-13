# Course Registration Project

This is a Java full stack course registration project built with:

- Spring Boot
- Spring Security
- Spring Data JPA
- Thymeleaf
- MySQL Database

## Features

- Student registration with email and password
- Student login using registered credentials
- Home page with course search
- One-click course enrollment
- Student dashboard to view enrolled courses and mark them completed
- Admin panel to create, update, and delete courses

## Default Admin Login

- Email: `admin@coursehub.com`
- Password: `Admin@123`

## Project Structure

- `src/main/java/com/course/registration/controller` : controllers for auth, student, and admin pages
- `src/main/java/com/course/registration/service` : business logic
- `src/main/java/com/course/registration/model` : JPA entities
- `src/main/resources/templates` : Thymeleaf UI pages
- `src/main/resources/static/css` : styling

## How To Run

1. Install Java 8 or later.
2. Make sure MySQL is running locally with:

- Username: `root`
- Password: `123456`

3. Install Maven and ensure `mvn` works in your terminal.
4. Run:

```bash
mvn spring-boot:run
```

5. Open:

- `http://localhost:8080/register` for student registration
- `http://localhost:8080/login` for login

## Notes

- Students are created through the registration form.
- Admin users are seeded automatically at application startup.
- Sample courses are also seeded automatically.
- The app connects to MySQL database `course_registration`.
