package com.example.firstevent.controller;

import com.example.firstevent.DataStore;
import com.example.firstevent.model.Course;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/courses")
public class CourseController {

    //查询所有课程
    @GetMapping
    public Collection<Course> list(){
        return DataStore.courses.values();
    }

    //添加课程
    @PostMapping
    public Course add(@RequestBody Course course){
        int newId = DataStore.courses.size() + 1;//容量+1
        course.setId(newId);//传参数，通过接口调用函数
        DataStore.courses.put(newId,course);
        return course;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){
        if(DataStore.courses.remove(id) != null){
            return "删除成功!";
        }
        return "删除失败,无此课程!";
    }
}
