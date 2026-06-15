package com.re.minipj;

import com.re.minipj.entity.Employee;
import com.re.minipj.exception.EmployeeNotFoundException;
import com.re.minipj.repository.EmployeeRepository;
import com.re.minipj.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void getAllEmployees_ReturnList() {

        when(repository.findAll())
                .thenReturn(
                        List.of(
                                new Employee()));

        List<Employee> employees =
                service.getAllEmployees();

        assertFalse(employees.isEmpty());
    }

    @Test
    void getById_Found() {

        Employee employee =
                new Employee(
                        1L,
                        "A",
                        "IT",
                        1000.0);

        when(repository.findById(1L))
                .thenReturn(
                        Optional.of(employee));

        Employee result =
                service.getById(1L);

        assertEquals(
                "A",
                result.getFullName());
    }

    @Test
    void getById_NotFound_ThrowException() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> service.getById(1L));
    }
}
