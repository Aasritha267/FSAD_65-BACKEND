package com.klu.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Milestone {
    @Id @GeneratedValue Long id;
    String name, description;
    boolean completed = false;
    @ManyToOne Project project;
}