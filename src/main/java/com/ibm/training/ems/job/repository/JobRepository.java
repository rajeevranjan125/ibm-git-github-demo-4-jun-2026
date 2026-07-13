package com.ibm.training.ems.job.repository;

import com.ibm.training.ems.job.model.Job;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data access layer for Job — owned by the Repository Engineer on Team Job.
 *
 * Spring Data JPA implements this interface for you at runtime — no method
 * bodies needed for standard CRUD (save, findById, findAll, deleteById, etc.).
 *
 * TODO (Lab): Add a finder method `List<Job> findByDepartmentId(Long departmentId);`
 */
@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // Add your custom finder method here.
    List<Job> findByMinSalaryGreaterThanEqualAndMaxSalaryLessThanEqual(Double min, Double max);
    List<Job> findByDepartmentId(Long departmentId);

}
