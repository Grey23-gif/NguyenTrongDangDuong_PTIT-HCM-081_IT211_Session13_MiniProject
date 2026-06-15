package com.re.minipj;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.re.minipj.controller.EmployeeController;
import com.re.minipj.entity.Employee;
import com.re.minipj.exception.EmployeeNotFoundException;
import com.re.minipj.service.EmployeeService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.http.MediaType;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllEmployees() throws Exception {

        when(service.getAllEmployees())
                .thenReturn(
                        List.of(
                                new Employee(
                                        1L,
                                        "A",
                                        "IT",
                                        1000.0)));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk());
    }

    @Test
    void getEmployeeByIdFound()
            throws Exception {

        when(service.getById(1L))
                .thenReturn(
                        new Employee(
                                1L,
                                "A",
                                "IT",
                                1000.0));

        mockMvc.perform(
                        get("/api/employees/1"))
                .andExpect(status().isOk());
    }

    @Test
    void getEmployeeByIdNotFound()
            throws Exception {

        when(service.getById(1L))
                .thenThrow(
                        new EmployeeNotFoundException(
                                "Not Found"));

        mockMvc.perform(
                        get("/api/employees/1"))
                .andExpect(
                        status().isNotFound());
    }

    @Test
    void createEmployee()
            throws Exception {

        Employee employee =
                new Employee(
                        null,
                        "A",
                        "IT",
                        1000.0);

        when(service.addEmployee(any()))
                .thenReturn(employee);

        mockMvc.perform(
                        post("/api/employees")
                                .contentType(
                                        MediaType.APPLICATION_JSON)
                                .content(
                                        objectMapper
                                                .writeValueAsString(
                                                        employee)))
                .andExpect(
                        status().isCreated());
    }
}
