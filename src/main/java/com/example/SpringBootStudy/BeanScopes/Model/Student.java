package com.example.SpringBootStudy.BeanScopes.Model;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Student {

    public Student() {
         System.out.println("Student Bean Created:"+ this.hashCode());
    }
}
//Eager initialization will be done : Bean will be created at the Startup
//By Default scope of a bean is Singleton
//Singleton Bean gets destroyed when we close our application , a fresh instance of a bean is created when we start the project.
//Prototype bean scope means a new instance of a bean is created each time the bean is requested.

//@RestController , @Service , @Component : all annotations Creates the bean

/*
Request Scope : New Bean/Instance is Created for each HTTP request.
Session Scope : for each session new bean is created , one session can have multiple API Requests .
Note : we can change the HTTP session from cookies in postman

When a bean depends on another bean with a scope that prevents immediate instantiation, a proxy is created to allow the dependent bean to be
instantiated without a delay.

We tried creating a prototype bean inside a singleton bean. we observed that the prototype bean is also getting created at the startup time only
and whenever we request the prototype bean the same instance is returned instead of creating a new instance every time.(This is a problem.)
To solve this problem we use : @Lookup
@Lookup : creates a subclass of ControllerLookup and Override the method getStudentBean()& gives its own implementation there.It uses CGLib library internally.
 */