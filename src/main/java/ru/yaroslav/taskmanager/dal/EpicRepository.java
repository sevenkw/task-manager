package ru.yaroslav.taskmanager.dal;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.yaroslav.taskmanager.dal.mappers.EpicRowMapper;
import ru.yaroslav.taskmanager.exception.NotFoundException;
import ru.yaroslav.taskmanager.model.Epic;

import java.util.List;
import java.util.Optional;

@Repository
public class EpicRepository {
    private final JdbcTemplate jdbcTemplate;
    private final EpicRowMapper mapper;

    private static final String CREATE_NEW_EPIC =
            "INSERT INTO epics (title, description, status, start_time, duration_minutes) VALUES (?, ?, ?::task_status, ?, ?) RETURNING id";
    private static final String GET_ALL_EPICS = "SELECT * FROM epics ORDER BY id";
    private static final String GET_EPIC_BY_ID = "SELECT * FROM epics WHERE id = ?";
    private static final String UPDATE_EPIC =
            "UPDATE epics SET title = ?, description = ?, status = ?::task_status, start_time = ?, duration_minutes = ? WHERE id = ? ";
    private static final String DELETE_ALL_EPICS = "DELETE FROM epics";
    private static final String DELETE_EPICS_BY_ID =
            "DELETE FROM epics WHERE id = ?";


    public EpicRepository(JdbcTemplate jdbcTemplate, EpicRowMapper mapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.mapper = mapper;
    }

    public Epic createNewEpic(Epic epic) {
        Long id = jdbcTemplate.queryForObject(CREATE_NEW_EPIC,
                Long.class,
                epic.getTitle(),
                epic.getDescription(),
                epic.getStatus().name(),
                epic.getStartTime(),
                epic.getDurationMinutes()
                );

        epic.setId(id);
        return epic;
    }

    public List<Epic> getAllEpics() {
        return jdbcTemplate.query(GET_ALL_EPICS, mapper);
    }

    public Optional<Epic> getEpicById(Long id) {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(GET_EPIC_BY_ID, mapper, id));
        } catch (EmptyResultDataAccessException ex) {
            return Optional.empty();
        }
    }

    public Epic updateEpic(Long id, Epic epic) {
        int res = jdbcTemplate.update(UPDATE_EPIC,
                epic.getTitle(),
                epic.getDescription(),
                epic.getStatus().name(),
                epic.getStartTime(),
                epic.getDurationMinutes(),
                id);

        if (res == 0) {
            throw new NotFoundException("Epic not found");
        }
        return getEpicById(id).orElseThrow(() -> new NotFoundException("Epic not found"));
    }

    public void deleteAllEpics() {
        jdbcTemplate.update(DELETE_ALL_EPICS);
    }


    public void deleteEpicById(Long id) {
        int res = jdbcTemplate.update(DELETE_EPICS_BY_ID, id);
        if (res == 0) {
            throw new NotFoundException("Эпическая задача с id = " + id + " не найдена");
        }
    }
}
