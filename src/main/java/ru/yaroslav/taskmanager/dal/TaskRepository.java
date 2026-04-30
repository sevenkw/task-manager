package ru.yaroslav.taskmanager.dal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.yaroslav.taskmanager.dal.mappers.TaskRowMapper;
import ru.yaroslav.taskmanager.exception.NotFoundException;
import ru.yaroslav.taskmanager.model.Task;

import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository {
    private final JdbcTemplate jdbcTemplate;
    private final TaskRowMapper mapper;

    private static final String GET_ALL_TASKS = "SELECT * FROM tasks";
    private static final String GET_TASK_BY_ID = "SELECT * FROM tasks WHERE id = ?";
    private static final String DELETE_TASK_BY_ID = "DELETE FROM tasks WHERE id = ?";
    private static final String DELETE_ALL_TASKS = "DELETE FROM tasks";
    private static final String CREATE_NEW_TASK =
            "INSERT INTO tasks (title, description, status, start_time, duration_minutes) VALUES (?, ?, ?::task_status, ?, ?) RETURNING id";
    private static final String UPDATE_TASK =
            "UPDATE tasks SET title = ?, description = ?, status = ?::task_status, start_time = ?, duration_minutes = ? WHERE id = ?";

    @Autowired
    public TaskRepository(JdbcTemplate jdbcTemplate, TaskRowMapper mapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.mapper = mapper;
    }

    public List<Task> getTasks() {
        return jdbcTemplate.query(GET_ALL_TASKS, mapper);
    }

    public Optional<Task> getTaskById(Long id) {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(GET_TASK_BY_ID, mapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    public void deleteTaskById(Long id) {
        int resultDelete = jdbcTemplate.update(DELETE_TASK_BY_ID, id);
        if (resultDelete == 0) {
            throw new NotFoundException("Задача с " + id + " не найдена");
        }
    }

    public void deleteAllTasks() {
        jdbcTemplate.update(DELETE_ALL_TASKS);
    }

    public Task createTask(Task task) {
        Long id = jdbcTemplate.queryForObject(CREATE_NEW_TASK, Long.class,
                task.getTitle(),
                task.getDescription(),
                task.getStatus().name(),
                task.getStartTime(),
                task.getDurationMinutes());
        task.setId(id);
        return task;
    }

    public Task updateTask(Long id, Task task) {
         int res = jdbcTemplate.update(UPDATE_TASK,
                task.getTitle(),
                task.getDescription(),
                task.getStatus().name(),
                task.getStartTime(),
                task.getDurationMinutes(),
                id);
         if (res == 0) {
             throw new NotFoundException("Задача с " + id + " не найдена");
         }
         return getTaskById(id).orElseThrow(() -> new NotFoundException("Задача с " + id + " не найдена"));
    }
}
