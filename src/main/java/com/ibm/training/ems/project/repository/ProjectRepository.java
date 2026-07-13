package com.ibm.training.ems.project.repository;

import com.ibm.training.ems.project.model.Project;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Data access layer for Project — owned by the Repository Engineer on Team
 * Project.
 *
 * Spring Data JPA implements this interface for you at runtime — no method
 * bodies needed for standard CRUD (save, findById, findAll, deleteById, etc.).
 *
 * TODO (Lab): Add a finder method `List<Project> findByDepartmentId(Long
 * departmentId);`
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    // Add your custom finder method here.
    // Added find by department id method in repository
    List<Project> findByDepartmentId(Long departmentId);
}
