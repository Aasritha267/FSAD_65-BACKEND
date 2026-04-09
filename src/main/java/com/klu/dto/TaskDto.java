package com.klu.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TaskDto {
    String title, description;
    LocalDate dueDate;
    Long assigneeId, projectId;
    String status;
}