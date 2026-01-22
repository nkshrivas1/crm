package com.crm.employee.service.impl;

import com.crm.employee.DTOs.EmployeeCreateDto;
import com.crm.employee.DTOs.ProjectCreateDto;
import com.crm.employee.model.Employee;
import com.crm.employee.model.Project;
import com.crm.employee.model.User;
import com.crm.employee.repository.EmployeeRepository;
import com.crm.employee.repository.ProjectRepository;
import com.crm.employee.repository.UserRepository;
import com.crm.employee.service.DepartmentService;
import com.crm.employee.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
// assign/{projectId}/{employeeId}?isManager=true/false
//department/assign/{departmentID}/{employeId}
@Service
public class ProjectServiceImpl implements ProjectService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProjectRepository projectRepository;

    public Project createProject(ProjectCreateDto projectDetails) {
        if(projectRepository.existsByName(projectDetails.getName())){
            throw new RuntimeException("Project already exists");
        }
        Project project = new Project();
        project.setProjectStatus(projectDetails.getProjectStatus());
        project.setName(projectDetails.getName());
        project.setDescription(projectDetails.getDescription());
        project.setStartDate(LocalDate.parse(projectDetails.getStartDate()));

        return projectRepository.save(project);
    }

    @Override
    public ResponseEntity<List<Project>> getAllProjects() {
        return new ResponseEntity(projectRepository.findAll(), HttpStatus.OK);
    }
}
