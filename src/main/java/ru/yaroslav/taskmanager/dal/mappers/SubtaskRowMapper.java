package ru.yaroslav.taskmanager.dal.mappers;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import ru.yaroslav.taskmanager.model.Subtask;
import ru.yaroslav.taskmanager.model.TaskStatus;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class SubtaskRowMapper implements RowMapper<Subtask> {

    @Nullable
    @Override
    public Subtask mapRow(ResultSet rs, int rowNum) throws SQLException {
        Subtask subtask = new Subtask();
        subtask.setId(rs.getLong("id"));
        subtask.setEpicId(rs.getLong("epic_id"));
        subtask.setTitle(rs.getString("title"));
        subtask.setDescription(rs.getString("description"));
        subtask.setStatus(TaskStatus.valueOf(rs.getString("status")));
        subtask.setStartTime(rs.getObject("start_time", java.time.OffsetDateTime.class));
        subtask.setDurationMinutes(rs.getObject("duration_minutes", Long.class));
        subtask.setCreatedAt(rs.getObject("created_at", java.time.OffsetDateTime.class));
        subtask.setUpdatedAt(rs.getObject("updated_at", java.time.OffsetDateTime.class));
        return subtask;
    }
}
