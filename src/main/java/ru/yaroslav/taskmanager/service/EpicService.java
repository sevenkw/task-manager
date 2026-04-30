package ru.yaroslav.taskmanager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.yaroslav.taskmanager.dal.EpicRepository;
import ru.yaroslav.taskmanager.exception.NotFoundException;
import ru.yaroslav.taskmanager.model.Epic;
import ru.yaroslav.taskmanager.model.TaskType;

import java.util.List;

@Service
public class EpicService {
    private final EpicRepository epicRepository;
    private final SystemService systemService;

    @Autowired
    public EpicService(EpicRepository epicRepository, SystemService systemService) {
        this.epicRepository = epicRepository;
        this.systemService = systemService;
    }

    public Epic createNewEpic(Epic epic) {
        return epicRepository.createNewEpic(epic);
    }

    public List<Epic> getAllEpics() {
        return epicRepository.getAllEpics();
    }

    public Epic getEpicById(Long epicId) {
        var stage = epicRepository.getEpicById(epicId)
                .orElseThrow(() -> new NotFoundException("Задача эпического уровня с id = " + epicId + " не найдена"));
        systemService.addToHistory(TaskType.EPIC, epicId);
        return stage;
    }

    public Epic updateEpic(Long id, Epic epic) {
        return epicRepository.updateEpic(id, epic);
    }

    public void deleteAllEpics() {
        epicRepository.deleteAllEpics();
    }

    public void deleteEpicById(Long id) {
        epicRepository.deleteEpicById(id);
    }
}
