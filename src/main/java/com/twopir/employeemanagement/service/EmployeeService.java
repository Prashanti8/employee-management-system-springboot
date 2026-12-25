package com.twopir.employeemanagement.service;

import com.twopir.employeemanagement.entity.Employee;
import com.twopir.employeemanagement.repository.EmployeeRepository;
import com.twopir.employeemanagement.exception.EmployeeNotFoundException;
import com.twopir.employeemanagement.exception.DuplicateEmailException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Create employee
    @Transactional
    public Employee createEmployee(Employee employee) {

        if (repository.existsByEmailIgnoreCase(employee.getEmail())) {
            throw new DuplicateEmailException(
                "Employee with this email already exists"
            );
        }

        employee.setId(null);
        return repository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(
                "Employee not found with ID: " + id
            ));
    }

    // Update employee
    @Transactional
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee = getEmployeeById(id);

        if (repository.existsByEmailIgnoreCaseAndIdNot(
                employee.getEmail(), id)) {
            throw new DuplicateEmailException(
                "Employee with this email already exists"
            );
        }

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setStatus(employee.getStatus());

        return repository.save(existingEmployee);
    }

    // Delete employee
    @Transactional
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        repository.delete(employee);
    }

    // Bonus feature 1: Search by name
    public List<Employee> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    // Bonus feature 2: Filter by department
    public List<Employee> filterByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }
}