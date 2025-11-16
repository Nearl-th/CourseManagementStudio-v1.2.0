package com.zjgsu.sjs.CourseManagementSystem.service;

import com.zjgsu.sjs.CourseManagementSystem.model.*;
import com.zjgsu.sjs.CourseManagementSystem.repository.*;
import com.zjgsu.sjs.CourseManagementSystem.web.BadRequestException;
import com.zjgsu.sjs.CourseManagementSystem.web.ConflictException;
import com.zjgsu.sjs.CourseManagementSystem.web.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             CourseRepository courseRepository,
                             StudentRepository studentRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    public List<Enrollment> listAll() {
        return enrollmentRepository.findAll();
    }

    public List<Enrollment> listByCourse(String courseId) {
        return enrollmentRepository.findByCourse_Id(courseId);
    }

    public List<Enrollment> listByStudent(String studentId) {
        return enrollmentRepository.findByStudent_Id(studentId);
    }

    @Transactional
    public Enrollment enroll(String courseId, String studentId) {
        Course c = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        Student s = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (enrollmentRepository.existsByCourse_IdAndStudent_Id(courseId, studentId)) {
            throw new ConflictException("Student already enrolled in this course");
        }
        if (c.getCapacity() != null && c.getEnrolled() != null && c.getEnrolled() >= c.getCapacity()) {
            throw new BadRequestException("Course capacity full");
        }

        Enrollment e = new Enrollment();
        e.setCourse(c);
        e.setStudent(s);
        e.setStatus(EnrollmentStatus.ACTIVE);
        enrollmentRepository.save(e);

        c.setEnrolled(c.getEnrolled() + 1);
        courseRepository.save(c);

        return e;
    }

    @Transactional
    public void drop(String enrollmentId) {
        Enrollment e = enrollmentRepository.findById(enrollmentId).orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));
        if (e.getStatus() == EnrollmentStatus.DROPPED) {
            throw new BadRequestException("Already dropped");
        }
        e.setStatus(EnrollmentStatus.DROPPED);
        enrollmentRepository.save(e);

        Course c = e.getCourse();
        c.setEnrolled(Math.max(0, c.getEnrolled()-1));
        courseRepository.save(c);
    }
}
