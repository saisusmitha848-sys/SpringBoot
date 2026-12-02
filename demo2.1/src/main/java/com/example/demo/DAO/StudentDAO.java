package com.example.demo.DAO;

import org.springframework.stereotype.Component;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component 
public class StudentDAO {
    
   private final StudentRepository repository;

   public StudentDAO(StudentRepository repository) {
      this.repository = repository;

   }
     // Insert a new row into the table 
   public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
   }
    
}
