package com.ibm.training.ems.job.controller;

import com.ibm.training.ems.job.model.Job;
import com.ibm.training.ems.job.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST endpoints for Job — owned by the Controller Engineer on Team Job.
 *
 * TODO (Lab): Add a new endpoint `GET /api/jobs/salary-range?min=..&max=..` that calls your new service method.
 */
@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    @GetMapping
    public List<Job> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Job create(@Valid @RequestBody Job item) {
        return service.create(item);
    }

    @PutMapping("/{id}")
    public Job update(@PathVariable Long id, @Valid @RequestBody Job item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

   @GetMapping("/salary-range")
public ResponseEntity<List<Job>> getJobsBySalaryRange(
        @RequestParam Double min,
        @RequestParam Double max) {

    List<Job> jobs = service.getJobsBySalaryRange(min, max);
    return ResponseEntity.ok(jobs);
}
}
