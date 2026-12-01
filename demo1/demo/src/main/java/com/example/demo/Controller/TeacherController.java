package com.example.demo.Controller;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController 
@RequestMapping("/teacher")
public class TeacherController {
    
    @PostMapping ("/leapYear/{year}")
   public int leapyear(@PathVariable int year){
     return year;
  }
}




    

