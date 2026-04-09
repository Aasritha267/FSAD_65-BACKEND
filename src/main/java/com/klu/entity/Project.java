package com.klu.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Project {
    @Id @GeneratedValue Long id;
    String name, description;
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    List<Task> tasks;
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    List<Milestone> milestones;
    @ManyToOne User admin;
}