package ru.yaroslav.taskmanager.dal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.yaroslav.taskmanager.dal.mappers.PrioritizedRowMapper;
import ru.yaroslav.taskmanager.dal.mappers.SystemRowMapper;
import ru.yaroslav.taskmanager.model.PrioritizedItem;
import ru.yaroslav.taskmanager.model.TaskHistoryItem;
import ru.yaroslav.taskmanager.model.TaskType;

import java.util.List;

@Repository
public class SystemRepository {
    private final JdbcTemplate jdbcTemplate;
    private final SystemRowMapper systemRowMapper;
    private final PrioritizedRowMapper prioritizedRowMapper;

    private static final String ADD_TO_HISTORY =
            "INSERT INTO task_history (task_type, task_id) VALUES (?::task_type, ?)";
    private static final String GET_HISTORY =
            "SELECT * FROM task_history ORDER BY viewed_at DESC LIMIT ? ";
    private static final String GET_ALL_PRIORITIZED =
            "  SELECT\n" +
                    "      'TASK'::task_type AS task_type,\n" +
                    "      t.id,\n" +
                    "      t.title,\n" +
                    "      t.description,\n" +
                    "      t.status,\n" +
                    "      t.start_time,\n" +
                    "      t.duration_minutes\n" +
                    "  FROM tasks AS t\n" +
                    "\n" +
                    "  UNION ALL\n" +
                    "\n" +
                    "  SELECT\n" +
                    "      'SUBTASK'::task_type AS task_type,\n" +
                    "      s.id,\n" +
                    "      s.title,\n" +
                    "      s.description,\n" +
                    "      s.status,\n" +
                    "      s.start_time,\n" +
                    "      s.duration_minutes\n" +
                    "  FROM subtasks AS s\n" +
                    "\n" +
                    "  ORDER BY start_time NULLS LAST, id;";

    @Autowired
    public SystemRepository(JdbcTemplate jdbcTemplate, SystemRowMapper systemRowMapper,  PrioritizedRowMapper prioritizedRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.systemRowMapper = systemRowMapper;
        this.prioritizedRowMapper = prioritizedRowMapper;
    }

    public List<TaskHistoryItem> getHistory(int limit) {
        return jdbcTemplate.query(GET_HISTORY, systemRowMapper, limit);
    }

    public void addToHistory(TaskType type, Long id) {
        jdbcTemplate.update(ADD_TO_HISTORY, type.name(), id);
    }

    public List<PrioritizedItem> getAllPrioritized() {
        return jdbcTemplate.query(GET_ALL_PRIORITIZED, prioritizedRowMapper);
    }
}
