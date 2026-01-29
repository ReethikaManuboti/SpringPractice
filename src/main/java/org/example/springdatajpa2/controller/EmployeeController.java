package org.example.springdatajpa2.controller;

import org.example.springdatajpa2.entity.Employee;
import org.example.springdatajpa2.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Create Employee under a Department
    @PostMapping("/department/{departmentId}")
    public Employee createEmployee(@RequestBody Employee employee, @PathVariable Long departmentId) {
        return employeeService.saveEmployee(employee, departmentId);
    }


    // Get all Employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // Get Employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        return employeeService.updateEmployee(id, employee);
    }

}
