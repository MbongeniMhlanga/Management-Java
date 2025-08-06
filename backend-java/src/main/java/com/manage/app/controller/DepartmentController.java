package com.manage.app.controller;

import com.manage.app.model.Department;
import com.manage.app.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService svc;

    @PostMapping
    public ResponseEntity<Department> add(@RequestBody Map<String, String> body) {
        return ResponseEntity.status(201).body(svc.add(body.get("name")));
    }

    @GetMapping
    public List<Department> all() {
        return svc.listAll();
    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return svc.getById(id);
    }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department dept) {
        return svc.update(id, dept);
    }

    @PatchMapping("/{id}")
    public Department patchName(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return svc.patchName(id, body.get("name"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        svc.delete(id);
    }
}
