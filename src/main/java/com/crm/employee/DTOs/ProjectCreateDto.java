package com.crm.employee.DTOs;

import com.crm.employee.enums.EmployeeStatus;
import com.crm.employee.enums.ProjectStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ProjectCreateDto {
    private String name;
    private String description;
    private ProjectStatus projectStatus;
    private String startDate;
        }
