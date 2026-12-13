package com.vikki.ownproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vikki.ownproject.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    
}
