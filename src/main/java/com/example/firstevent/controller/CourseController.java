package com.example.firstevent.controller;

import com.example.firstevent.DataStore;
import com.example.firstevent.model.Course;
import com.example.firstevent.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;


@RestController
@RequestMapping("/courses")
public class CourseController
{

    @Autowired
    private CourseRepository courseRepository;
    //查询所有课程
    @GetMapping
    public Collection<Course> list()
    {
        return courseRepository.findAll();
        //return DataStore.courses.values();
    }

    //添加课程
    @PostMapping
    public Course add(@RequestBody Course course)
    {
        return courseRepository.save(course);
        /*int newId = DataStore.courses.size() + 1;//递增
        course.setId(newId);//传参数，通过接口调用函数
        DataStore.courses.put(newId,course);
        return course;*/
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id)
    {
        if(courseRepository.existsById(id))
        {
            courseRepository.deleteById(id);
            //if(DataStore.courses.remove(id) != null)
            return "删除成功!";
        }
        return "删除失败,无此课程!";
    }
}
