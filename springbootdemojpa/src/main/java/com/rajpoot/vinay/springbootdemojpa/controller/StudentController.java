package com.rajpoot.vinay.springbootdemojpa.controller;

import com.rajpoot.vinay.springbootdemojpa.model.Student;
import com.rajpoot.vinay.springbootdemojpa.repo.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class StudentController {

//    List<Student> ls=new ArrayList<>();
//    @GetMapping("/hello")
//    public String hello(){
//        return "welcome to first api";
//    }
//    @GetMapping("students")
//    public List<Student> getstudents(){
//        return ls;
//    }
//
//    @PostMapping("/addstudent")
//    public String addStudent(@RequestBody Student student){
//        ls.add(student);
//        return "Student Added Successfully";
//    }


    @Autowired
    private Repository repo;

    @PostMapping("/add")
    public Student add(@RequestBody Student student) {
        return repo.save(student);
    }

    @GetMapping("/all")
    public List<Student> all() {
        return repo.findAll();
    }
}
