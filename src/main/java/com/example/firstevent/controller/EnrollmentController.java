package com.example.firstevent.controller;

import com.example.firstevent.DataStore;
import com.example.firstevent.model.Course;
import com.example.firstevent.model.Enrollment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentController {

    // 学生选课 (POST /enroll?studentId=1&courseId=101)
    @PostMapping("/enroll")
    public String enroll(@RequestParam Integer studentId,
                         @RequestParam Integer courseId){
        // 检查学生和课程是否存在
        if (!DataStore.students.containsKey(studentId)) {
            return "学生不存在";
        }
        if (!DataStore.courses.containsKey(courseId)) {
            return "课程不存在";
        }
        String key = studentId + "-" + courseId;
        if(DataStore.enrollments.containsKey(key)){
            return "已选过此课程";
        }
        DataStore.enrollments.put(key, new Enrollment(studentId, courseId));
        return "选课成功";
    }

    // 查看某学生的选课列表
    @GetMapping("/students/{studentId}/courses")
    public List<Course> getCoursesByStudent(@PathVariable Integer studentId){
        List<Integer> courseIds = DataStore.getCourseIdsByStudent(studentId);
        List<Course> result = new ArrayList<>();
        for (Integer cid : courseIds) {
            Course c = DataStore.courses.get(cid);
            if (c != null) result.add(c);
        }
        return result;
    }
}
