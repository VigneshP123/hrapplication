package com.vikki.ownproject.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.vikki.ownproject.exception.DepartmentHasEmployeesException;
import com.vikki.ownproject.repository.DepartmentRepository;
import com.vikki.ownproject.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private DepartmentService departmentService;

    @Test
    void deleteDepartmentDeletesWhenNoEmployeesAreAssigned() {
        when(employeeRepository.existsByDepartment_Id(12L)).thenReturn(false);

        departmentService.deleteDepartment(12L);

        verify(departmentRepository).deleteById(12L);
    }

    @Test
    void deleteDepartmentRejectsDepartmentsWithEmployees() {
        when(employeeRepository.existsByDepartment_Id(12L)).thenReturn(true);

        assertThrows(DepartmentHasEmployeesException.class,
                () -> departmentService.deleteDepartment(12L));

        verify(departmentRepository, never()).deleteById(12L);
    }
}
