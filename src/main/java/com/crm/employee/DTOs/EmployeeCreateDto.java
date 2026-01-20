package com.crm.employee.DTOs;

import com.crm.employee.enums.EmployeeStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmployeeCreateDto {
    private String name;
    private String email;
    private String phone;
    private String designation;
    private EmployeeStatus status;
    private LocalDate joiningDate;
    private BigDecimal salary;
    private String username;
    private String password;
}
