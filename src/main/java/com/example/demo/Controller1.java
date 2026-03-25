package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Controller1 {

    @RequestMapping("/students")
    public List<Student> getStudents() {
        Student s1 = new Student("satyarth",19,"A","12345","satyarth@example.com");
        Student s2 = new Student("Jeevan",19,"A","12346","satyarth1@example.com");
        Student s3 = new Student("sankar",19,"A","12347","sankar@example.com");
        Student s4 = new Student("Jeevan",19,"A","12348","jeevan@example.com");
        return List.of(s1, s2, s3, s4);
    }
}