package com.example.firstevent.repository;

import com.example.firstevent.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer>
{

}

