package com.hitech.taskmanager.controller;

import com.hitech.taskmanager.model.Task;
import com.hitech.taskmanager.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Task Management API", description = "Distributed API for managing tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Operation(summary = "Retrieve all tasks", description = "Fetches a normalized list of tasks from PostgreSQL")
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @Operation(summary = "Create a new task", description = "Saves a new task to the database")
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        return ResponseEntity.ok(taskService.createTask(task));
    }
}