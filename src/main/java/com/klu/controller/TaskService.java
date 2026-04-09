package com.klu.controller;

import java.util.List;

import com.klu.entity.Task;

public interface TaskService {

	List<Task> getByProject(Long projectId);

}
