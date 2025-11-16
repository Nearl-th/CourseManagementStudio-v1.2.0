package com.zjgsu.sjs.CourseManagementSystem.repository;

import com.zjgsu.sjs.CourseManagementSystem.model.Enrollment;
import com.zjgsu.sjs.CourseManagementSystem.model.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, String> {
    List<Enrollment> findByCourse_Id(String courseId);
    List<Enrollment> findByStudent_Id(String studentId);
    Optional<Enrollment> findByCourse_IdAndStudent_Id(String courseId, String studentId);
    long countByCourse_IdAndStatus(String courseId, EnrollmentStatus status);
    boolean existsByCourse_IdAndStudent_Id(String courseId, String studentId);
    boolean existsByStudent_Id(String studentId);
}
