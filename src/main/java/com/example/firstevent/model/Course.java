package com.example.firstevent.model;


import jakarta.persistence.*;

@Entity
@Table(name = "course")
public class Course
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;

    public Course() {}

    public Course(String name)
    {
        this.name = name;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
