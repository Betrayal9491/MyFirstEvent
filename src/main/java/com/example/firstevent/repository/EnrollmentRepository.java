package com.example.firstevent.repository;

import com.example.firstevent.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer>
{
    boolean existsByStudentIdAndCourseId(Integer studentId, Integer courseId);

    @Query("SELECT e.courseId FROM Enrollment e WHERE e.studentId = :studentId")
    List<Integer> findCourseIdsByStudentId(@Param("studentId") Integer studentId);
}
