package com.crm.employee.service;

import com.crm.employee.DTOs.EmployeeCreateDto;
import com.crm.employee.model.Employee;

public interface EmployeeService {
    public Employee createEmployee(EmployeeCreateDto employeeDetails);
}
