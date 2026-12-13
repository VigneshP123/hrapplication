package com.vikki.ownproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vikki.ownproject.entity.Employee;

public interface EmployeeRepository  extends JpaRepository<Employee, Long>{

    boolean existsByEmail(String email);
     List<Employee> findByDepartment_DepartmentNameIgnoreCase(
            String departmentName);
}
