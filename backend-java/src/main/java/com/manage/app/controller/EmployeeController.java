package com.manage.app.controller;

import com.manage.app.dto.EmployeeDTO;
import com.manage.app.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService svc;

    @PostMapping
    public EmployeeDTO add(@RequestBody EmployeeDTO dto) {
        return svc.add(dto);
    }

    @GetMapping
    public List<EmployeeDTO> all() {
        return svc.listAll();
    }
@GetMapping("/department/{departmentId}/employees")
public List<EmployeeDTO> getEmployeesByDepartment(@PathVariable Long departmentId) {
    return svc.getEmployeesByDepartment(departmentId);
}

    @GetMapping("/{id}")
    public EmployeeDTO get(@PathVariable Long id) {
        return svc.getById(id);
    }

  @GetMapping("/by-email")
public EmployeeDTO getByEmail(@RequestParam String email) {
    return svc.getByEmail(email);
}


    @PutMapping("/{id}")
    public EmployeeDTO update(@PathVariable Long id, @RequestBody EmployeeDTO dto) {
        return svc.update(id, dto);
    }

    @PatchMapping("/{id}")
    public EmployeeDTO patch(@PathVariable Long id, @RequestBody EmployeeDTO dto) {
        return svc.patch(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        svc.delete(id);
    }
    
}
