package com.manage.app.service;

import com.manage.app.exception.ApiException;
import com.manage.app.model.Department;
import com.manage.app.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository repo;

    public Department add(String name) {
        if (repo.findByNameIgnoreCase(name).isPresent())
            throw new ApiException(HttpStatus.CONFLICT, "Department already exists");
        return repo.save(new Department(name));
    }

    public List<Department> listAll() {
        return repo.findAll();
    }

    public Department getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Department not found"));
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
        getById(id); // Ensures existence
        repo.deleteById(id);
    }
}
