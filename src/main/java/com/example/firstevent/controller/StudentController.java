package com.example.firstevent.controller;


import com.example.firstevent.DataStore;
import com.example.firstevent.model.Student;
import com.example.firstevent.repository.CourseRepository;
import com.example.firstevent.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController
{

    @Autowired
    private StudentRepository studentRepository;
    //查询所有学生
    @GetMapping
    public List<Student> list()
    {
        return studentRepository.findAll();
        //return DataStore.students.values();
    }

    //添加学生
    @PostMapping
    public Student add(@RequestBody Student student)
    {
        return studentRepository.save(student);
        /*int newId = DataStore.students.size() + 1;//容量+1
        student.setId(newId);//传参数，通过接口调用函数
        DataStore.students.put(newId,student);
        return student;*/
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id)
    {
        if(studentRepository.existsById(id))
        {
            studentRepository.deleteById(id);
            //if(DataStore.students.remove(id) != null)
                return "删除成功!";
        }
        return "删除失败,查无此人!";
    }

}
