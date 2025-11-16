package com.zjgsu.sjs.CourseManagementSystem.service;

import com.zjgsu.sjs.CourseManagementSystem.model.Student;
import com.zjgsu.sjs.CourseManagementSystem.repository.StudentRepository;
import com.zjgsu.sjs.CourseManagementSystem.web.ConflictException;
import com.zjgsu.sjs.CourseManagementSystem.web.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> listAll() {
        return studentRepository.findAll();
    }

    public Student getById(String id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }

    @Transactional
    public Student create(Student student) {
        if (studentRepository.existsByStudentId(student.getStudentId())) {
            throw new ConflictException("studentId already exists");
        }
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new ConflictException("email already exists");
        }
        return studentRepository.save(student);
    }

    @Transactional
    public Student update(String id, Student update) {
        Student s = getById(id);
        if (!s.getStudentId().equals(update.getStudentId()) && studentRepository.existsByStudentId(update.getStudentId())) {
            throw new ConflictException("studentId already exists");
        }
        if (!s.getEmail().equals(update.getEmail()) && studentRepository.existsByEmail(update.getEmail())) {
            throw new ConflictException("email already exists");
        }
        s.setStudentId(update.getStudentId());
        s.setName(update.getName());
        s.setMajor(update.getMajor());
        s.setGrade(update.getGrade());
        s.setEmail(update.getEmail());
        return studentRepository.save(s);
    }

    @Transactional
    public void delete(String id) {
        Student s = getById(id);
        studentRepository.delete(s);
    }
}
