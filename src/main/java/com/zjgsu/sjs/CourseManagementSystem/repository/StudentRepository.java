package com.zjgsu.sjs.CourseManagementSystem.repository;

import com.zjgsu.sjs.CourseManagementSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, String> {
    Optional<Student> findByStudentId(String studentId);
    Optional<Student> findByEmail(String email);
    boolean existsByStudentId(String studentId);
    boolean existsByEmail(String email);
    List<Student> findByMajor(String major);
    List<Student> findByGrade(Integer grade);
}
