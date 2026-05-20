package com.jpa.test.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jpa.test.dao.EmployeeRepository;
import com.jpa.test.entities.Employee;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // GET ALL
    @GetMapping("/employees")
    public Iterable<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // GET BY ID
    @GetMapping("/employee/{id}")
    public Optional<Employee> getEmployeeById(
            @PathVariable Integer id) {

        return employeeRepository.findById(id);
    }

    // POST
    @PostMapping("/employee")
    public Employee createEmployee(
            @RequestBody Employee employee) {

        return employeeRepository.save(employee);
    }

    // UPDATE
    @PutMapping("/employee/{id}")
    public Employee updateEmployee(
            @PathVariable Integer id,
            @RequestBody Employee updatedEmployee) {

        Employee employee = employeeRepository.findById(id).orElseThrow();

        employee.setName(updatedEmployee.getName());
        employee.setDepartment(updatedEmployee.getDepartment());
        employee.setSalary(updatedEmployee.getSalary());

        return employeeRepository.save(employee);
    }

    // DELETE
    @DeleteMapping("/employee/{id}")
    public String deleteEmployee(
            @PathVariable Integer id) {

        employeeRepository.deleteById(id);

        return "Employee deleted successfully";
    }
}