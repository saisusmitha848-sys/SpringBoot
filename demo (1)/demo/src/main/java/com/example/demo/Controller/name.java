package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController 
@RequestMapping ("/api")
public class name {

     @PostMapping("/students")
    public String leapyear(){
        return "Sai";
  }

   @GetMapping("/students")
    public String leapyear1(){
        return "Sai";
  }

  @GetMapping("/id/{id}")
    public String leapyear1(@PathVariable String id){
        return id;
    }
      
    @PutMapping("/id/{id}")
    public String leapyear5(@PathVariable String id){
        return id;
    }

    @DeleteMapping("/id/{id}")
    public String leapyear8(@PathVariable String id){
        return id;
}
}





    

