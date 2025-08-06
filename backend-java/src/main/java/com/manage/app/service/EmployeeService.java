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
public class EmployeeService {

   /**@Autowired*/
    private final EmployeeRepository employeeRepo;
   // @Autowired
    private final DepartmentRepository departmentRepo;

    private EmployeeDTO toDTO(Employee emp) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(emp.getId());
        dto.setName(emp.getName());
        dto.setEmail(emp.getEmail());
        dto.setRole(emp.getRole());
        dto.setSalary(emp.getSalary());
        if (emp.getDepartment() != null) {
            dto.setDepartment_id(emp.getDepartment().getId());
            dto.setDepartment_name(emp.getDepartment().getName());
        }
        return dto;
    }


    public List<EmployeeDTO> getEmployeesByDepartment(Long departmentId) {
    List<Employee> employees = employeeRepo.findByDepartment_Id(departmentId);
    return employees.stream().map(this::toDTO).collect(Collectors.toList());
}

    public EmployeeDTO add(EmployeeDTO dto) {
        if (employeeRepo.findByEmailIgnoreCase(dto.getEmail()).isPresent())
            throw new ApiException(HttpStatus.CONFLICT, "Email already exists");

        Department dept = departmentRepo.findById(dto.getDepartment_id())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Department not found"));

        Employee emp = new Employee(null, dto.getName(), dto.getEmail(), dto.getRole(), dto.getSalary(), dept);
        Employee saved = employeeRepo.save(emp);
        return toDTO(saved);
    }

    public List<EmployeeDTO> listAll() {
        return employeeRepo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public EmployeeDTO getById(Long id) {
        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Employee not found"));
        return toDTO(emp);
    }

    public EmployeeDTO getByEmail(String email) {
        Employee emp = employeeRepo.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Employee not found"));
        return toDTO(emp);
    }

    public EmployeeDTO update(Long id, EmployeeDTO dto) {
        Employee existing = employeeRepo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Employee not found"));

        Department dept = departmentRepo.findById(dto.getDepartment_id())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Department not found"));

        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setRole(dto.getRole());
        existing.setSalary(dto.getSalary());
        existing.setDepartment(dept);

        Employee updated = employeeRepo.save(existing);
        return toDTO(updated);
    }

    public EmployeeDTO patch(Long id, EmployeeDTO dto) {
        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Employee not found"));

        if (dto.getName() != null) emp.setName(dto.getName());
        if (dto.getEmail() != null) emp.setEmail(dto.getEmail());
        if (dto.getRole() != null) emp.setRole(dto.getRole());
        if (dto.getSalary() != 0) emp.setSalary(dto.getSalary());
        if (dto.getDepartment_id() != null) {
            Department dept = departmentRepo.findById(dto.getDepartment_id())
                    .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Department not found"));
            emp.setDepartment(dept);
        }

        Employee patched = employeeRepo.save(emp);
        return toDTO(patched);
    }

    public void delete(Long id) {
        if (!employeeRepo.existsById(id))
            throw new ApiException(HttpStatus.NOT_FOUND, "Employee not found");
        employeeRepo.deleteById(id);
    }
}
