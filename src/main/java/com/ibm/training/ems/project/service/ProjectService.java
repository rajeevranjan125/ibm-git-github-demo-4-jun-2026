package com.ibm.training.ems.project.service;

import com.ibm.training.ems.project.model.Project;
import com.ibm.training.ems.project.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    public List<Project> getAll() {
        return repository.findAll();
    }

    public Optional<Project> getById(Long id) {
        return repository.findById(id);
    }

    public Project create(Project item) {
        return repository.save(item);
    }

    public Project update(Long id, Project updated) {
        updated.setId(id);
        return repository.save(updated);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Project> getActiveProjects() {
        return repository.findAll()
                .stream()
                .filter(project ->
                        project.getEndDate() == null ||
                        project.getEndDate().isAfter(LocalDate.now()))
                .toList();
    }
}