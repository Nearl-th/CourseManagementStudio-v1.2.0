package com.zjgsu.sjs.CourseManagementSystem.controller;

import com.zjgsu.sjs.CourseManagementSystem.model.Enrollment;
import com.zjgsu.sjs.CourseManagementSystem.service.EnrollmentService;
import com.zjgsu.sjs.CourseManagementSystem.web.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ApiResponse<List<Enrollment>> list() {
        return ApiResponse.success(enrollmentService.listAll());
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<Enrollment>> byCourse(@PathVariable String courseId) {
        return ApiResponse.success(enrollmentService.listByCourse(courseId));
    }

    @GetMapping("/student/{studentId}")
    public ApiResponse<List<Enrollment>> byStudent(@PathVariable String studentId) {
        return ApiResponse.success(enrollmentService.listByStudent(studentId));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> enroll(@RequestBody Map<String, String> body) {
        String courseId = body.get("courseId");
        String studentId = body.get("studentId");
        Enrollment e = enrollmentService.enroll(courseId, studentId);
        return ResponseEntity.status(201).body(ApiResponse.created(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> drop(@PathVariable String id) {
        enrollmentService.drop(id);
        return ResponseEntity.noContent().build();
    }
}
