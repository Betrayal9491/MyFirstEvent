package com.example.firstevent.model;

public class Enrollment {
    private Integer studentId;
    private Integer courseId;

    public Enrollment(Integer studentId, Integer courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public Integer getCourseId() {
        return courseId;
    }
}
