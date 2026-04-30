package ru.yaroslav.taskmanager.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.yaroslav.taskmanager.model.Subtask;
import ru.yaroslav.taskmanager.service.SubtaskService;

import java.util.List;

//контроллер для подзадач
@RestController
@RequestMapping("/subtasks")
@Validated
public class SubtaskController {
    private final SubtaskService subtaskService;

    @Autowired
    public SubtaskController(SubtaskService subtaskService) {
        this.subtaskService = subtaskService;
    }

    @GetMapping
    public List<Subtask> getAllSubtasks() {
        return subtaskService.getAllSubtasks();
    }

    @GetMapping("/{id}")
    public Subtask getSubtaskById(@PathVariable @Positive Long id) {
        return subtaskService.getSubtaskById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSubtaskById(@PathVariable @Positive Long id) {
        subtaskService.deleteSubtaskById(id);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAllSubtasks() {
        subtaskService.deleteAllSubtasks();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Subtask createSubtask(@RequestBody @Valid Subtask subtask) {
        return subtaskService.createSubtask(subtask);
    }

    @PutMapping("/{id}")
    public Subtask updateSubtask(@PathVariable @Positive Long id, @RequestBody @Valid Subtask subtask) {
        return subtaskService.updateSubtask(id, subtask);
    }
}
