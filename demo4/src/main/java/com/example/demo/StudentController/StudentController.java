package com.example.demo.StudentController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/student")
public class StudentController {
       @GetMapping("/details")
       public String getMethodName() {
           return "I am Sai. I am friend of sandhya. we are studing in AI&DS department" ;
       }

       @GetMapping("/name")
       public String name() {
           return "Sai" ;

       }
       @GetMapping("/department")
       public String dept() {
           return "Java Full Stack" ;

     }
}

