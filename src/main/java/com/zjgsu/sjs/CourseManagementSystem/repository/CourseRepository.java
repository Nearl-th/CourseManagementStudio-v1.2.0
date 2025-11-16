package com.zjgsu.sjs.CourseManagementSystem.repository;

import com.zjgsu.sjs.CourseManagementSystem.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, String> {
    Optional<Course> findByCode(String code);
    List<Course> findByInstructor_Id(String instructorId);
    List<Course> findByCapacityGreaterThan(Integer enrolled);
    List<Course> findByTitleContainingIgnoreCase(String keyword);

    @Query("select c from Course c where c.capacity > c.enrolled")
    List<Course> findWithRemainingCapacity();
}
