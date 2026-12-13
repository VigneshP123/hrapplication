package com.vikki.ownproject.controller;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.vikki.ownproject.exception.DepartmentHasEmployeesException;
import com.vikki.ownproject.service.DepartmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(DepartmentController.class)
class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DepartmentService departmentService;

    @Test
    void deleteDepartmentReturnsNoContent() throws Exception {
        mockMvc.perform(delete("/api/departments/{id}", 12L))
                .andExpect(status().isNoContent());

        verify(departmentService).deleteDepartment(12L);
    }

    @Test
    void deleteDepartmentWithEmployeesReturnsConflict() throws Exception {
        doThrow(new DepartmentHasEmployeesException(
                "Cannot delete department 12 because it has employees"))
                .when(departmentService).deleteDepartment(12L);

        mockMvc.perform(delete("/api/departments/{id}", 12L))
                .andExpect(status().isConflict());
    }
}
