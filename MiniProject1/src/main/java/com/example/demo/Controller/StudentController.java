package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.Student;

import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(101, "Rahul", 21,
                "Male", "CSE", "rahul@gmail.com", 85.5));
    }
    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }
    @GetMapping("/{id}")
    public Object getStudent(@PathVariable int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return "Student not found";
    }
    @GetMapping("/department")
    public ArrayList<Student> getByDepartment(
                 @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }
    @GetMapping("/search")
    public ArrayList<Student> searchByName(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }
    @GetMapping("/filter")
    public ArrayList<Student> filterByMarks(
            @RequestParam double minMarks) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() >= minMarks) {
                result.add(s);
            }
        }
        return result;
    }
    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);
        return "Student added successfully";
    }
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,
                               @RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setStudentName(student.getStudentName());
                s.setAge(student.getAge());
                s.setGender(student.getGender());
                s.setDepartment(student.getDepartment());
                s.setEmail(student.getEmail());
                s.setMarks(student.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }
    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }
    @GetMapping("/above90")
    public ArrayList<Student> above90() {
        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() > 90) {
                result.add(s);
            }
        }
        return result;
    }
    @GetMapping("/topper")
    public Object getTopper() {
        if (students.isEmpty()) {
            return "No students available";
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }
        return topper;
    }
    @GetMapping("/average")
    public double averageMarks() {
        if (students.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        return total / students.size();
    }
}