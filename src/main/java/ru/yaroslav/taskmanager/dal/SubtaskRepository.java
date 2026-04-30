package ru.yaroslav.taskmanager.dal;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.yaroslav.taskmanager.dal.mappers.SubtaskRowMapper;
import ru.yaroslav.taskmanager.exception.NotFoundException;
import ru.yaroslav.taskmanager.model.Subtask;

import java.util.List;
import java.util.Optional;

@Repository
public class SubtaskRepository {
    private final JdbcTemplate jdbcTemplate;
    private final SubtaskRowMapper mapper;

    private static final String GET_ALL_SUBTASKS = "SELECT * FROM subtasks ORDER BY id";
    private static final String GET_SUBTASK_BY_ID = "SELECT * FROM subtasks WHERE id = ?";
    private static final String DELETE_SUBTASK_BY_ID = "DELETE FROM subtasks WHERE id = ?";
    private static final String DELETE_ALL_SUBTASKS = "DELETE FROM subtasks";
    private static final String CREATE_SUBTASK =
            "INSERT INTO subtasks (epic_id, title, description, status, start_time, duration_minutes) VALUES (?, ?, ?, ?::task_status, ?, ?) RETURNING id";
    private static final String UPDATE_SUBTASK =
            "UPDATE subtasks SET epic_id = ?, title = ?, description = ?, status = ?::task_status, start_time = ?, duration_minutes = ? WHERE id = ?";

    public SubtaskRepository(JdbcTemplate jdbcTemplate, SubtaskRowMapper mapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.mapper = mapper;
    }

    public List<Subtask> getAllSubtasks() {
        return jdbcTemplate.query(GET_ALL_SUBTASKS, mapper);
    }

    public Optional<Subtask> getSubtaskById(Long id) {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(GET_SUBTASK_BY_ID, mapper, id));
        } catch (EmptyResultDataAccessException ex) {
            return Optional.empty();
        }
    }

    public void deleteSubtaskById(Long id) {
        int deletedRows = jdbcTemplate.update(DELETE_SUBTASK_BY_ID, id);
        if (deletedRows == 0) {
            throw new NotFoundException("Подзадача с id = " + id + " не найдена");
        }
    }

    public void deleteAllSubtasks() {
        jdbcTemplate.update(DELETE_ALL_SUBTASKS);
    }

    public Subtask createSubtask(Subtask subtask) {
        Long id = jdbcTemplate.queryForObject(CREATE_SUBTASK, Long.class,
                subtask.getEpicId(),
                subtask.getTitle(),
                subtask.getDescription(),
                subtask.getStatus().name(),
                subtask.getStartTime(),
                subtask.getDurationMinutes()
                );

        subtask.setId(id);
        return getSubtaskById(id).orElseThrow(() -> new NotFoundException("Подзадача с id = " + id + " не найдена"));
    }

    public Subtask updateSubtask(Long id, Subtask subtask) {
        int updatedRows = jdbcTemplate.update(UPDATE_SUBTASK,
                subtask.getEpicId(),
                subtask.getTitle(),
                subtask.getDescription(),
                subtask.getStatus().name(),
                subtask.getStartTime(),
                subtask.getDurationMinutes(),
                id);
        if (updatedRows == 0) {
            throw new NotFoundException("Подзадача с id = " + id + " не найдена");
        }
        return getSubtaskById(id).orElseThrow(() -> new NotFoundException("Подзадача с id = " + id + " не найдена"));
    }
}
