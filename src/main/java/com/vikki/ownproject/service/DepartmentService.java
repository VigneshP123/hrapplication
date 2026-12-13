package com.vikki.ownproject.service;

import com.vikki.ownproject.entity.Department;
import com.vikki.ownproject.exception.DepartmentHasEmployeesException;
import com.vikki.ownproject.repository.DepartmentRepository;
import com.vikki.ownproject.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {
    
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DepartmentService(
            DepartmentRepository departmentRepository,
            EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        if (employeeRepository.existsByDepartment_Id(id)) {
            throw new DepartmentHasEmployeesException(
                    "Cannot delete department " + id + " because it has employees");
        }

        departmentRepository.deleteById(id);
    }
}
