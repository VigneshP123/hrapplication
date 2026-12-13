package com.vikki.ownproject.service;

import com.vikki.ownproject.entity.Department;
import com.vikki.ownproject.repository.DepartmentRepository;

public class DepartmentService {
    
    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }
}
