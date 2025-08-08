package com.manage.app.repository;

import com.manage.app.model.Department;
import com.manage.app.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartment_Id(Long deptId);
    List<Employee> findByDepartment(Department department);

     Optional<Employee> findByEmailIgnoreCase(String email); // ✅ Add this line
}
