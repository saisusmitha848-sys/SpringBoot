package com.example.demo.WelcomeController;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;





@RestController 
public class Welcome {

  @GetMapping("/welcome")
  public String welcome() {
    return "Welcome to spring boot Development";
  }

  @GetMapping("/about")
    public String about(){
        return "My name is sai. I am student of AI&DS";
    }
      


}
    

    

