package com.mall.harini.employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    // Get all employees
    public List<Employee> listAll() {
        return repo.findAll();
    }

    // Save new employee
    public Employee save(Employee employee) {
        return repo.save(employee);
    }

    // Get employee by id
    public Employee get(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Delete employee by id
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // Update employee
    public Employee update(Long id, Employee employee) {
        employee.setEmployeeId(id);
        return repo.save(employee);
    }

    // Check if employee exists
    public boolean existsById(Long id) {
        return repo.existsById(id);
    }

    // Count employees
    public long countEmployees() {
        return repo.count();
    }
}