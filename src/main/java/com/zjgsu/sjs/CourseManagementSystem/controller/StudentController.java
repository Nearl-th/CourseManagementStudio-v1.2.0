package com.zjgsu.sjs.CourseManagementSystem.controller;

import com.zjgsu.sjs.CourseManagementSystem.model.Student;
import com.zjgsu.sjs.CourseManagementSystem.service.StudentService;
import com.zjgsu.sjs.CourseManagementSystem.repository.EnrollmentRepository;
import com.zjgsu.sjs.CourseManagementSystem.web.ApiResponse;
import com.zjgsu.sjs.CourseManagementSystem.web.ConflictException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    private final EnrollmentRepository enrollmentRepository;

    public StudentController(StudentService studentService, EnrollmentRepository enrollmentRepository) {
        this.studentService = studentService;
        this.enrollmentRepository = enrollmentRepository;
    }

    @GetMapping
    public ApiResponse<List<Student>> list() {
        return ApiResponse.success(studentService.listAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Student> get(@PathVariable String id) {
        return ApiResponse.success(studentService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> create(@RequestBody Student student) {
        Student s = studentService.create(student);
        return ResponseEntity.status(201).body(ApiResponse.created(s));
    }

    @PutMapping("/{id}")
    public ApiResponse<Student> update(@PathVariable String id, @RequestBody Student student) {
        return ApiResponse.success(studentService.update(id, student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (enrollmentRepository.existsByStudent_Id(id)) {
            throw new ConflictException("Cannot delete: student has enrollment records");
        }
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
