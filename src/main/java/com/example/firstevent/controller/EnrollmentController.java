package com.example.firstevent.controller;

import com.example.firstevent.DataStore;
import com.example.firstevent.model.Course;
import com.example.firstevent.model.Enrollment;
import com.example.firstevent.repository.CourseRepository;
import com.example.firstevent.repository.EnrollmentRepository;
import com.example.firstevent.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class EnrollmentController
{

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // 学生选课 (POST /enroll?studentId=1&courseId=101)
    @PostMapping("/enroll")
    public String enroll(@RequestParam Integer studentId,
                         @RequestParam Integer courseId)
    {
        // 检查学生和课程是否存在
        if (!studentRepository.existsById(studentId))//if (!DataStore.students.containsKey(studentId))
        {
            return "学生不存在";
        }
        if (!courseRepository.existsById(courseId))//if (!DataStore.courses.containsKey(courseId))
        {
            return "课程不存在";
        }
        String key = studentId + "-" + courseId;
        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId))//if(DataStore.enrollments.containsKey(key))
        {
            return "已选过此课程";
        }
        Enrollment enrollment = new Enrollment(studentId,courseId);
        enrollmentRepository.save(enrollment);//DataStore.enrollments.put(key, new Enrollment(studentId, courseId));
        return "选课成功";
    }

    // 查看某学生的选课列表
    @GetMapping("/students/{studentId}/courses")
    public List<Course> getCoursesByStudent(@PathVariable Integer studentId)
    {
        if (!studentRepository.existsById(studentId))
        {
            return List.of(); // 返回空列表
        }
        List<Integer> courseIds = enrollmentRepository.findCourseIdsByStudentId(studentId);
        return courseIds.stream()
                .map(courseRepository::findById)
                .filter(java.util.Optional::isPresent)
                .map(java.util.Optional::get)
                .collect(Collectors.toList());
        /*List<Integer> courseIds = DataStore.getCourseIdsByStudent(studentId);
        List<Course> result = new ArrayList<>();
        for (Integer cid : courseIds)
        {
            Course c = DataStore.courses.get(cid);
            if (c != null) result.add(c);
        }
        return result;*/
    }
}
