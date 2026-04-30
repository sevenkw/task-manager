package ru.yaroslav.taskmanager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.yaroslav.taskmanager.dal.SystemRepository;
import ru.yaroslav.taskmanager.model.PrioritizedItem;
import ru.yaroslav.taskmanager.model.TaskHistoryItem;
import ru.yaroslav.taskmanager.model.TaskType;

import java.util.List;

@Service
public class SystemService {
    private final SystemRepository systemRepository;

    @Autowired
    public SystemService(SystemRepository systemRepository) {
        this.systemRepository = systemRepository;
    }

    public List<TaskHistoryItem> getHistory(int limit) {
        return systemRepository.getHistory(limit);
    }

    public void addToHistory(TaskType type, Long id) {
        systemRepository.addToHistory(type, id);
    }

    public List<PrioritizedItem> getAllPrioritized() {
        return systemRepository.getAllPrioritized();
    }
}
