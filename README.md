# CourseManagementSystem

Java Spring Boot application for campus course selection system.

## Package path
All Java source files are under:
`src/main/java/com/zjgsu/sjs/CourseManagementSystem`

## How to run (Dev - H2)
1. Java 17+ and Maven installed.
2. Build: `mvn clean package`
3. Run: `java -jar target/course-management-1.1.0.jar` (profile `dev` active by default)

H2 console: http://localhost:8080/h2-console

## Production (MySQL)
Edit `src/main/resources/application-prod.yml` with DB credentials and run with:
`--spring.profiles.active=prod`

## APIs
- Courses: `/api/courses`
- Students: `/api/students`
- Enrollments: `/api/enrollments`

Responses follow uniform wrapper:
`{ "code": 200, "message": "Success", "data": ... }`

