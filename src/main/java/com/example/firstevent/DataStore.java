package com.example.firstevent;

import com.example.firstevent.model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class DataStore
{
    // 学生表
    public static final Map<Integer, Student> students = new ConcurrentHashMap<>();
    // 课程表
    public static final Map<Integer, Course> courses = new ConcurrentHashMap<>();
    // 选课表：key = studentId + "-" + courseId, value = Enrollment
    public static final Map<String, Enrollment> enrollments = new ConcurrentHashMap<>();

    /*static
    {
        // 初始化一些假数据，方便测试
        students.put(1, new Student(1, "张三"));
        students.put(2, new Student(2, "李四"));
        courses.put(101, new Course(101, "数学"));
        courses.put(102, new Course(102, "英语"));
    }*/

    // 获取学生选的所有课程ID
    public static List<Integer> getCourseIdsByStudent(Integer studentId)
    {
        return enrollments.values().stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .map(Enrollment::getCourseId)
                .collect(Collectors.toList());
    }
}