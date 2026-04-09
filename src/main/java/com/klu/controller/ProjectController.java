package com.klu.controller;

import com.klu.entity.Project;
import com.klu.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService service;

    @PostMapping
    public Project create(@RequestBody Project project) { return service.create(project); }
    
    @GetMapping
    public List<Project> getAll() { return service.getAll(); }
    
    @GetMapping("/{id}")
    public Project getById(@PathVariable Long id) { return service.getById(id); }
    
    @PutMapping("/{id}")
    public Project update(@PathVariable Long id, @RequestBody Project project) {
        return service.update(id, project);
    }
}