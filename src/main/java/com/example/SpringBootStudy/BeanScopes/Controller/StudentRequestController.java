package com.example.SpringBootStudy.BeanScopes.Controller;

import com.example.SpringBootStudy.BeanScopes.Model.Student;
import com.example.SpringBootStudy.BeanScopes.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Scope("request")
public class StudentRequestController{

    @Autowired
    private Student student;

    @Autowired
    private StudentService service;

    @GetMapping("/students")
    public void getStudent(){
        System.out.println("Student Bean:"+ student.hashCode());
        System.out.println("Service Bean:"+ service.getStudent().hashCode());
    }
}
