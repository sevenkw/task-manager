package ru.yaroslav.taskmanager.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.yaroslav.taskmanager.model.Epic;
import ru.yaroslav.taskmanager.service.EpicService;

import java.util.List;

@RestController
@RequestMapping("/epics")
@Validated
public class EpicController {
    private final EpicService epicService;

    @Autowired
    public EpicController(EpicService epicService) {
        this.epicService = epicService;
    }

    @GetMapping
    public List<Epic> getAllEpics() {
        return epicService.getAllEpics();
    }

    @GetMapping("/{id}")
    public Epic getEpicById(@PathVariable @Positive Long id) {
        return epicService.getEpicById(id);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Epic createEpic(@RequestBody @Valid Epic epic) {
        return epicService.createNewEpic(epic);
    }

    @PutMapping("/{id}")
    public Epic updateEpic(@PathVariable @Positive Long id, @RequestBody @Valid Epic epic) {
        return epicService.updateEpic(id, epic);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAllEpics() {
        epicService.deleteAllEpics();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEpicById(@PathVariable @Positive Long id) {
        epicService.deleteEpicById(id);
    }

}
