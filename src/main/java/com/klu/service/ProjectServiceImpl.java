package com.klu.service;

import com.klu.entity.Project;
import com.klu.repository.ProjectRepository;
import com.klu.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository repository;

    @Override
    public Project create(Project project) { return repository.save(project); }
    @Override
    public List<Project> getAll() { return repository.findAll(); }
    @Override
    public Project getById(Long id) { return repository.findById(id).orElse(null); }
    @Override
    public Project update(Long id, Project project) {
        project.setId(id);
        return repository.save(project);
    }
}