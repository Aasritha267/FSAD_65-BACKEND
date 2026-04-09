package com.klu.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Task {
    @Id @GeneratedValue Long id;
    String title, description;
    @Enumerated(EnumType.STRING)
    Status status = Status.PENDING;
    LocalDate dueDate;
    @ManyToOne User assignee;
    @ManyToOne Project project;
}

enum Status { PENDING, IN_PROGRESS, COMPLETED }