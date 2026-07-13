package com.ibm.training.ems.employee.repository;

import com.ibm.training.ems.employee.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data access layer for Employee — owned by the Repository Engineer on Team Employee.
 *
 * Spring Data JPA implements this interface for you at runtime — no method
 * bodies needed for standard CRUD (save, findById, findAll, deleteById, etc.).
 *
 * TODO (Lab): Add a finder method `List<Employee> findByDepartmentId(Long departmentId);`
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Add your custom finder method here.
    List<Employee> findByDepartmentId(Long departmentId);

}
