package com.zjgsu.sjs.CourseManagementSystem.service;

import com.zjgsu.sjs.CourseManagementSystem.model.Course;
import com.zjgsu.sjs.CourseManagementSystem.repository.CourseRepository;
import com.zjgsu.sjs.CourseManagementSystem.web.ConflictException;
import com.zjgsu.sjs.CourseManagementSystem.web.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> listAll() {
        return courseRepository.findAll();
    }

    public Course getById(String id) {
        return courseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }

    @Transactional
    public Course create(Course course) {
        courseRepository.findByCode(course.getCode()).ifPresent(c -> {
            throw new ConflictException("Course code already exists");
        });
        return courseRepository.save(course);
    }

    @Transactional
    public Course update(String id, Course update) {
        Course c = getById(id);
        if (!c.getCode().equals(update.getCode())) {
            courseRepository.findByCode(update.getCode()).ifPresent(existing -> {
                throw new ConflictException("Course code already exists");
            });
        }
        c.setCode(update.getCode());
        c.setTitle(update.getTitle());
        c.setInstructor(update.getInstructor());
        c.setSchedule(update.getSchedule());
        c.setCapacity(update.getCapacity());
        return courseRepository.save(c);
    }

    @Transactional
    public void delete(String id) {
        Course c = getById(id);
        courseRepository.delete(c);
    }
}
