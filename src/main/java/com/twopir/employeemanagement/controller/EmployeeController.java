package com.twopir.employeemanagement.controller;

import com.twopir.employeemanagement.entity.Employee;
import com.twopir.employeemanagement.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // Create employee
    @PostMapping
    public ResponseEntity<Employee> createEmployee(
            @Valid @RequestBody Employee employee) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createEmployee(employee));
    }

    // Get all employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return ResponseEntity.ok(service.getAllEmployees());
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(service.getEmployeeById(id));
    }

    // Update employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable("id") Long id,
            @Valid @RequestBody Employee employee) {

        return ResponseEntity.ok(
                service.updateEmployee(id, employee));
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable("id") Long id) {

        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    // Bonus 1: Search by name
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchByName(
            @RequestParam("name") String name) {

        return ResponseEntity.ok(service.searchByName(name));
    }

    // Bonus 2: Filter by department
    @GetMapping("/department")
    public ResponseEntity<List<Employee>> filterByDepartment(
            @RequestParam("department") String department) {

        return ResponseEntity.ok(
                service.filterByDepartment(department));
    }
}