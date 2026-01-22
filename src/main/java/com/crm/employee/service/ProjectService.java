package com.crm.employee.service;

import com.crm.employee.DTOs.EmployeeCreateDto;
import com.crm.employee.DTOs.ProjectCreateDto;
import com.crm.employee.model.Employee;
import com.crm.employee.model.Project;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProjectService {
    public Project createProject(ProjectCreateDto projectDetails);

    ResponseEntity<List<Project>> getAllProjects();
}
