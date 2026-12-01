package com.example.demo.StudentController;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/Student")
public class StudentController {
    @GetMapping("/details")
    public String getMethodName() {
        return "Name:Sai, RollNo:30b5, Department: AI&DS";
    }

    @GetMapping("/name")
    public String getMethodName1() {
        return "Sai";
    }

    @GetMapping("/department")
    public String getMethodName2() {
        return "AI&DS";
    }

    @GetMapping("/")
    public String getMethodName3() {
        return "Sandhya, 3074, AI&DS";
    }

}