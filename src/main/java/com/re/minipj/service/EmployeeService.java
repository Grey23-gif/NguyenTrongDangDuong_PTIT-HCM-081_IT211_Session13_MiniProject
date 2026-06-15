package com.re.minipj.service;

import com.re.minipj.entity.Employee;
import com.re.minipj.exception.EmployeeNotFoundException;
import com.re.minipj.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> {

                    logger.warn(
                            "Employee not found with id: {}",
                            id);

                    return new EmployeeNotFoundException(
                            "Employee not found");
                });
    }

    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Employee updateEmployee(
            Long id,
            Employee employee) {

        Employee existing = getById(id);

        existing.setFullName(employee.getFullName());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());

        return repository.save(existing);
    }

    public void deleteEmployee(Long id) {

        Employee employee = getById(id);

        repository.delete(employee);
    }
}