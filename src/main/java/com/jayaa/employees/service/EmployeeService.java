package com.jayaa.employees.service;

import com.jayaa.employees.exception.EmployeeNotFoundException;
import com.jayaa.employees.model.Employee;
import com.jayaa.employees.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmployeeService {

    private final EmployeeRepository repository;

    // ── READ ─────────────────────────────────────────────────

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    public List<Employee> getByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    // ── CREATE ────────────────────────────────────────────────

    @Transactional
    public Employee createEmployee(Employee employee) {
        if (employee.getEmail() != null
                && repository.existsByEmailIgnoreCase(employee.getEmail())) {
            throw new IllegalArgumentException(
                    "Email already in use: " + employee.getEmail());
        }
        return repository.save(employee);
    }

    // ── UPDATE ────────────────────────────────────────────────

    @Transactional
    public Employee updateEmployee(Long id, Employee updated) {
        Employee existing = getEmployeeById(id);

        // Check email uniqueness only if it changed
        if (updated.getEmail() != null
                && !updated.getEmail().equalsIgnoreCase(existing.getEmail())
                && repository.existsByEmailIgnoreCase(updated.getEmail())) {
            throw new IllegalArgumentException(
                    "Email already in use: " + updated.getEmail());
        }

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        existing.setSalary(updated.getSalary());
        return repository.save(existing);
    }

    // ── DELETE ────────────────────────────────────────────────

    @Transactional
    public void deleteEmployee(Long id) {
        if (!repository.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
