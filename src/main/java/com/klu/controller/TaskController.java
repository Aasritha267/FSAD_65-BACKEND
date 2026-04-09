package com.klu.controller;

import com.klu.dto.TaskDto;
import com.klu.entity.Task;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService service;

    @PostMapping
    public Task create(@RequestBody TaskDto dto) {
		return null; /* Convert DTO to entity */ }
    
    @GetMapping("/project/{projectId}")
    public List<Task> getByProject(@PathVariable Long projectId) { return service.getByProject(projectId); }
    
    @PutMapping("/{id}/progress")
    public Task updateProgress(@PathVariable Long id, @RequestBody TaskDto dto) {
		return null; /* Update status */ }
}