package com.klu.controller;

import com.klu.entity.User;
import com.klu.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository repository;

    @PostMapping
    public User create(@RequestBody User user) { return repository.save(user); }
    
    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) { return repository.findById(id).orElse(null); }
}