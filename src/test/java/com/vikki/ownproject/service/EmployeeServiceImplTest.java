package com.vikki.ownproject.service;

import static org.mockito.Mockito.verify;

import com.vikki.ownproject.repository.DepartmentRepository;
import com.vikki.ownproject.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void deleteEmployeeDelegatesToRepository() {
        employeeService.deleteEmployee(12L);

        verify(employeeRepository).deleteById(12L);
    }
}
