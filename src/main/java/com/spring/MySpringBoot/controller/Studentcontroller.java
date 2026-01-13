package com.spring.MySpringBoot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.spring.MySpringBoot.model.Student;

@Controller
public class Studentcontroller {

    
    @GetMapping("/insert")
    @ResponseBody
    public Student insertStudent1(@RequestBody Student st) {
      
        
        return st;
    }
    @GetMapping("/insert1/{name}/{place}")
    @ResponseBody
    public Student insertStudent(@PathVariable String name,@PathVariable String place) {
        Student s1=new Student(name,place);
        
        
        return s1;
    }
    @GetMapping("/insert2")
    @ResponseBody
    public Student insertStudent2(@RequestParam String name,@RequestParam String place ) {
        Student s2=new Student(name,place);
        
        return s2;
    }
}
