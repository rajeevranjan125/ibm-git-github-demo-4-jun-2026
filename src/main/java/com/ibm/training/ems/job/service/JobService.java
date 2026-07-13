package com.ibm.training.ems.job.service;

import com.ibm.training.ems.job.model.Job;
import com.ibm.training.ems.job.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Business logic layer for Job — owned by the Service Engineer on Team Job.
 *
 * TODO (Lab): Add a method `List<Job> getBySalaryRange(Double min, Double max)` that filters jobs whose minSalary/maxSalary fall in range.
 */
@Service
public class JobService {

    private final JobRepository repository;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    public List<Job> getAll() {
        return repository.findAll();
    }

    public Optional<Job> getById(Long id) {
        return repository.findById(id);
    }

    public Job create(Job item) {
        return repository.save(item);
    }

    public Job update(Long id, Job updated) {
        updated.setId(id);
        return repository.save(updated);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Add your new method here.
    public List<Job> getBySalaryRange(Double min, Double max) {
        return repository.findByMinSalaryGreaterThanEqualAndMaxSalaryLessThanEqual(min, max);
    }
}
