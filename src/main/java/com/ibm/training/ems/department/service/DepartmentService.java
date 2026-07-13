package com.ibm.training.ems.department.service;

import com.ibm.training.ems.department.model.Department;
import com.ibm.training.ems.department.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Business logic layer for Department — owned by the Service Engineer on Team
 * Department.
 *
 * TODO (Lab): Add a method `long getTotalDepartments()` that returns
 * repository.count().
 */


@Service
public class DepartmentService {

	private final DepartmentRepository repository;

	public DepartmentService(DepartmentRepository repository) {
		this.repository = repository;
	}

	public List<Department> getAll() {
		return repository.findAll();
	}

	public Optional<Department> getById(Long id) {
		return repository.findById(id);
	}

	public Department create(Department item) {
		return repository.save(item);
	}

	public Department update(Long id, Department updated) {
		updated.setId(id);
		return repository.save(updated);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}

	// Add your new method here.
	// Rushi Changes -Team 2
	public long getTotalDepartments() {
		return repository.count();
	}


}
