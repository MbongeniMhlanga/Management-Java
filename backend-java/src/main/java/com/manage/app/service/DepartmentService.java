package com.manage.app.service;

import com.manage.app.dto.EmployeeDTO;
import com.manage.app.exception.ApiException;
import com.manage.app.model.Department;
import com.manage.app.model.Employee;
import com.manage.app.repository.DepartmentRepository;
import com.manage.app.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository repo;        // Department repository
    private final EmployeeRepository empRepo;       // Employee repository

    public Department add(String name) {
        if (repo.findByNameIgnoreCase(name).isPresent()) {
            throw new ApiException(HttpStatus.CONFLICT, "Department already exists");
        }
        return repo.save(new Department(name));
    }

    public List<Department> listAll() {
        return repo.findAll();
    }

    public Department getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Department not found"));
    }

    public Department update(Long id, Department newDept) {
        Department old = getById(id);
        old.setName(newDept.getName());
        return repo.save(old);
    }

    public Department patchName(Long id, String name) {
        Department dept = getById(id);
        dept.setName(name);
        return repo.save(dept);
    }

    public void delete(Long id) {
        getById(id); // Check existence
        repo.deleteById(id);
    }

    public List<EmployeeDTO> getEmployeesByDepartment(Long departmentId) {
        Department dept = repo.findById(departmentId)
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));

        List<Employee> employees = empRepo.findByDepartment(dept);

        return employees.stream()
    .map(emp -> new EmployeeDTO(
        emp.getId(),
        emp.getName(),
        emp.getEmail(),
        emp.getRole(),
        emp.getSalary(),
        emp.getDepartment() != null ? emp.getDepartment().getId() : null,
        emp.getDepartment() != null ? emp.getDepartment().getName() : null
    ))
    .collect(Collectors.toList());

    }
}
