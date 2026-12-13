package com.vikki.ownproject.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.vikki.ownproject.entity.Employee;

public interface EmployeeService {



    Employee createEmployee(Employee employee);
    
    List<Employee> getAllEmployees();
    List<Employee> searchByDepartment(String department);
    Page<Employee> getEmployees(int page, int size,
                                String sortBy, String direction);
     EmployeeResponse createEmploye(EmployeeRequest request);
    void deleteEmployee(Long id);
}
