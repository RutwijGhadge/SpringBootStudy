package com.example.SpringBootStudy.BeanScopes.Controller.PrototypeInsideSingleton;

import com.example.SpringBootStudy.BeanScopes.Model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public abstract class ControllerStudent {

//    @Autowired
//    public Student student;

    public ControllerStudent(){
        System.out.println("Student Controller Bean Created:"+ this.hashCode());
    }

    @GetMapping("/prototypeStudent")
    public int getStudent(){
        return getStudentBean().hashCode();
    }

    @Lookup
    public abstract Student getStudentBean();
}
