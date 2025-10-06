package com.assignment.AssignmentJava;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {


    @GetMapping("/employees")
    public List<Employee> getEmployees() {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Jayasri", 50000));
        employees.add(new Employee(2, "chinna", 45000));
        employees.add(new Employee(3, "Geetha", 60000));

        return employees;
    }
}
