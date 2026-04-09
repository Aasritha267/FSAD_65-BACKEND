package com.klu.service;

import com.klu.entity.Project;
import java.util.List;

public interface ProjectService {
    Project create(Project project);
    List<Project> getAll();
    Project getById(Long id);
    Project update(Long id, Project project);
}