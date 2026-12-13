
package com.vikki.ownproject.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.vikki.ownproject.entity.Department;
import com.vikki.ownproject.entity.Employee;
import com.vikki.ownproject.exception.DuplicateEmailException;
import com.vikki.ownproject.repository.DepartmentRepository;
import com.vikki.ownproject.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    // Create Employee using Department ID
    @Override
    public EmployeeResponse createEmploye(EmployeeRequest request) {

        // Check duplicate email
        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(
                    "Email already exists: " + request.getEmail());
        }

        // Find Department
        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow();

        // Create Employee
        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        employee.setDepartment(department);

        Employee saved = employeeRepository.save(employee);

        // Return DTO
        return new EmployeeResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getSalary(),
                department.getDepartmentName()
        );
    }

    // Get All Employees
    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Search Employee by Department Name
    @Override
    public List<Employee> searchByDepartment(String department) {

        return employeeRepository
                .findByDepartment_DepartmentNameIgnoreCase(department);
    }

    // Pagination and Sorting
    @Override
    public Page<Employee> getEmployees(
            int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return employeeRepository.findAll(pageable);
    }

    @Override
    public Employee createEmployee(Employee employee) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createEmployee'");
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
