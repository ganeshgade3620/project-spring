package com.innox.springbootpractice.controller.mongo;

import com.innox.springbootpractice.model.mongo.EmployeeDocument;
import com.innox.springbootpractice.service.EmployeeMongoServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class EmployeeV1ControllerTest {

    private MockMvc mockMvc;

    @Mock
    private EmployeeMongoServiceImpl employeeMongoService;

    @InjectMocks
    private EmployeeV1Controller employeeV1Controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(employeeV1Controller).build();
    }

    @Test
    void testGetAllEmployees() throws Exception {
        EmployeeDocument emp1 = new EmployeeDocument();
        emp1.setId("1");
        emp1.setName("John");
        emp1.setRole("Developer");
        emp1.setDepartment("IT");
        emp1.setSalary(5000.0);
        emp1.setDateOfJoining(LocalDate.of(2022, 1, 10));
        emp1.setActive(true);

        EmployeeDocument emp2 = new EmployeeDocument();
        emp2.setId("2");
        emp2.setName("Jane");
        emp2.setRole("Tester");
        emp2.setDepartment("QA");
        emp2.setSalary(4500.0);
        emp2.setDateOfJoining(LocalDate.of(2021, 5, 15));
        emp2.setActive(true);

        List<EmployeeDocument> employees = Arrays.asList(emp1, emp2);
        when(employeeMongoService.getAll()).thenReturn(employees);

        mockMvc.perform(get("/employee/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("John"))
                .andExpect(jsonPath("$[1].role").value("Tester"));

        verify(employeeMongoService, times(1)).getAll();
    }

    @Test
    void testCreateModel() throws Exception {
        String employeeJson = """
            {
                "id": "3",
                "name": "Mark",
                "department": "Finance",
                "role": "Manager",
                "salary": 7500.0,
                "dateOfJoining": "2023-02-01",
                "active": true
            }
        """;

        mockMvc.perform(post("/employee/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employeeJson))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));

        verify(employeeMongoService, times(1)).saveModel(any(EmployeeDocument.class));
    }
}
