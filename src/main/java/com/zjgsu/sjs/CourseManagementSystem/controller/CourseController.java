package com.zjgsu.sjs.CourseManagementSystem.controller;

import com.zjgsu.sjs.CourseManagementSystem.model.Course;
import com.zjgsu.sjs.CourseManagementSystem.service.CourseService;
import com.zjgsu.sjs.CourseManagementSystem.web.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ApiResponse<List<Course>> list() {
        return ApiResponse.success(courseService.listAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Course> get(@PathVariable String id) {
        return ApiResponse.success(courseService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> create(@RequestBody Course course) {
        Course c = courseService.create(course);
        return ResponseEntity.status(201).body(ApiResponse.created(c));
    }

    @PutMapping("/{id}")
    public ApiResponse<Course> update(@PathVariable String id, @RequestBody Course course) {
        return ApiResponse.success(courseService.update(id, course));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
