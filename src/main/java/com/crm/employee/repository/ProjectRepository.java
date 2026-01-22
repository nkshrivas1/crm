package com.crm.employee.repository;

import com.crm.employee.model.Employee;
import com.crm.employee.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {
    boolean existsByName(String name);
}
