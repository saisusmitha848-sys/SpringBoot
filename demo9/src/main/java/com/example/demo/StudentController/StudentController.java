package com.example.demo.StudentController;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class StudentController {

    List<String> students = new ArrayList<>();

    @GetMapping("/students")
    public List<String> getStudents() {
        return students;
    }

    @GetMapping("/students/{id}")
    public String getStudent(@PathVariable int id) {
        if (id >= 0 && id < students.size()) {
            return students.get(id);
        }
        return "Student not found";
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody String student) {
        students.add(student);
        return "Student added successfully";
    }

    @PutMapping("/students/{id}")
    public String updateStudent(@PathVariable int id,
                               @RequestBody String student) {
        if (id >= 0 && id < students.size()) {
            students.set(id, student);
            return "Student updated successfully";
        }
        return "Student not found";
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        if (id >= 0 && id < students.size()) {
            students.remove(id);
            return "Student deleted successfully";
        }
        return "Student not found";
    }
}