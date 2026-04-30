package ru.yaroslav.taskmanager.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.yaroslav.taskmanager.dal.TaskRepository;
import ru.yaroslav.taskmanager.exception.NotFoundException;
import ru.yaroslav.taskmanager.model.Task;
import ru.yaroslav.taskmanager.model.TaskType;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final SystemService systemService;

    @Autowired
    public TaskService(TaskRepository taskRepository, SystemService systemService) {
        this.taskRepository = taskRepository;
        this.systemService = systemService;
    }

    public List<Task> getAllTasks() {
        return taskRepository.getTasks();
    }

    public Task getOneTask(Long id) {
        var stage = taskRepository.getTaskById(id).orElseThrow(() -> new NotFoundException("Задача не найдена"));
        systemService.addToHistory(TaskType.TASK, id);
        return stage;
    }

    public void deleteById(Long id) {
        taskRepository.deleteTaskById(id);
    }

    public void deleteAllTasks() {
        taskRepository.deleteAllTasks();
    }

    public Task createNewTask(Task task) {
       return taskRepository.createTask(task);
    }

    public Task updateTask(Long id, Task task) {
        return taskRepository.updateTask(id, task);
    }
}
