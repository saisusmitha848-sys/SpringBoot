
package com.example.demo.EmployeeController;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class EmployeeController {

    List<Employee> employees = new ArrayList<>();

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return employees;
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployee(@PathVariable int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee e) {
        employees.add(e);
        return "Employee added successfully";
    }

    @PutMapping("/employees/{id}")
    public String updateSalary(@PathVariable int id,
                               @RequestBody Employee newEmployee) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setSalary(newEmployee.getSalary());
                return "Employee salary updated successfully";
            }
        }
        return "Employee not found";
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                employees.remove(e);
                return "Employee deleted successfully";
            }
        }
        return "Employee not found";
    }
}