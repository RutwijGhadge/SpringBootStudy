package com.example.SpringBootStudy.BeanScopes.Controller;

import com.example.SpringBootStudy.BeanScopes.Model.Student;
import com.example.SpringBootStudy.BeanScopes.Service.StudentService;
import com.example.SpringBootStudy.BeanScopes.Service.StudentServiceSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Scope("session")
public class StudentSessionController {

    @Autowired
    public Student student;

    @Autowired
    public StudentServiceSession studentServiceSession;

    @GetMapping("/sessionBean")
    public void getStudentObject(){
        System.out.println("Student Object Address:"+student.hashCode());
        System.out.println("Student Object from Service layer:"+ studentServiceSession.getStudent().hashCode());
    }
}
