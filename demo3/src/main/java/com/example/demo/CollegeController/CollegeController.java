package com.example.demo.CollegeController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/college")
public class CollegeController {
       @GetMapping("/name")
       public String getMethodName() {
           return "Mother Theresa" ;
       }

       @GetMapping("/department")
       public String department() {
           return "AI & DS" ;

       }
       @GetMapping("/Course")
       public String Course() {
           return "Java Full Stack" ;

       }

       }