package com.klu.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Group {
    @Id @GeneratedValue Long id;
    String name;
    @ManyToMany
    @JoinTable(name = "group_users")
    List<User> students;
    @OneToOne(mappedBy = "group")
    Project project;
}