package ru.yaroslav.taskmanager.service;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.yaroslav.taskmanager.dal.SubtaskRepository;
import ru.yaroslav.taskmanager.exception.NotFoundException;
import ru.yaroslav.taskmanager.model.Subtask;
import ru.yaroslav.taskmanager.model.TaskType;

import java.util.List;

@Service
public class SubtaskService {
    private final SubtaskRepository subtaskRepository;
    private final SystemService systemService;

    @Autowired
    public SubtaskService(SubtaskRepository subtaskRepository, SystemService systemService) {
        this.subtaskRepository = subtaskRepository;
        this.systemService = systemService;
    }

    public List<Subtask> getAllSubtasks() {
        return subtaskRepository.getAllSubtasks();
    }

    public Subtask getSubtaskById(Long id) {
        Subtask subtask = subtaskRepository.getSubtaskById(id)
                .orElseThrow(() -> new NotFoundException("Подзадача с id = " + id + " не найдена"));
        systemService.addToHistory(TaskType.SUBTASK, id);
        return subtask;
    }

    public void deleteSubtaskById(Long id) {
        subtaskRepository.deleteSubtaskById(id);
    }

    public void deleteAllSubtasks() {
        subtaskRepository.deleteAllSubtasks();
    }

    public Subtask createSubtask(@Valid Subtask subtask) {
        return subtaskRepository.createSubtask(subtask);
    }

    public Subtask updateSubtask(Long id, @Valid Subtask subtask) {
        return subtaskRepository.updateSubtask(id, subtask);
    }
}
