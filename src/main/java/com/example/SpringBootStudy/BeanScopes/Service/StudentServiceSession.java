package com.example.SpringBootStudy.BeanScopes.Service;

import com.example.SpringBootStudy.BeanScopes.Model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("session")
public class StudentServiceSession {

    @Autowired
    public Student student;

    public Student getStudent(){
        return student;
    }
}
