package com.crm.employee.service;

import com.crm.employee.DTOs.EmployeeCreateDto;
import com.crm.employee.model.Employee;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface DepartmentService {
    public Employee createEmployee(EmployeeCreateDto employeeDetails);

    ResponseEntity<List<Employee>> getAllEmployees();
}
