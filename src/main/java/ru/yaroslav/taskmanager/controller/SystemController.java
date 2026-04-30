package ru.yaroslav.taskmanager.controller;

import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.yaroslav.taskmanager.model.PrioritizedItem;
import ru.yaroslav.taskmanager.model.TaskHistoryItem;
import ru.yaroslav.taskmanager.service.SystemService;

import java.util.List;

//тут будет история задач, и приоритетный задачи которые сейчас есть
/*
4. SystemController (или MetaController)

  - служебные ручки
  - GET sys/prioritized
  - GET sys/health (для проверки доступности приложения)
* */
@RestController
@RequestMapping("/system")
@Validated
public class SystemController {
    private final SystemService systemService;

    @Autowired
    public SystemController(SystemService systemService) {
        this.systemService = systemService;
    }

    @GetMapping("/history")
    public List<TaskHistoryItem> getHistory(@RequestParam(defaultValue = "50") @Positive int limit) {
        return systemService.getHistory(limit);
    }

    @GetMapping("/prioritized")
    public List<PrioritizedItem> getAllPrioritized() {
        return systemService.getAllPrioritized();
    }
}
