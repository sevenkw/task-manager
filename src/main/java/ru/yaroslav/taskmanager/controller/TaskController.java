package ru.yaroslav.taskmanager.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.yaroslav.taskmanager.model.Task;
import ru.yaroslav.taskmanager.service.TaskService;

import java.util.List;

/*   1. TaskController
  - PUT tasks/{id}
  */
@RestController
@RequestMapping("/tasks")
@Validated
public class TaskController {
    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable @Positive Long id) {
        return taskService.getOneTask(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTaskById(@PathVariable @Positive Long id) {
        taskService.deleteById(id);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAllTasks() {
        taskService.deleteAllTasks();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@RequestBody @Valid Task task) {
        return taskService.createNewTask(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable @Positive Long id, @RequestBody @Valid Task task) {
        return taskService.updateTask(id, task);
    }

}
