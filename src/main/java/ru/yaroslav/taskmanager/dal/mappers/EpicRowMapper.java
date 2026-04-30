package ru.yaroslav.taskmanager.dal.mappers;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import ru.yaroslav.taskmanager.model.Epic;
import ru.yaroslav.taskmanager.model.TaskStatus;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class EpicRowMapper implements RowMapper<Epic> {
    @Nullable
    @Override
    public Epic mapRow(ResultSet rs, int rowNum) throws SQLException {
        Epic epic = new Epic();
        epic.setId(rs.getLong("id"));
        epic.setTitle(rs.getString("title"));
        epic.setDescription(rs.getString("description"));
        epic.setStatus(TaskStatus.valueOf(rs.getString("status")));
        epic.setStartTime(rs.getObject("start_time", java.time.OffsetDateTime.class));
        epic.setDurationMinutes(rs.getObject("duration_minutes", Long.class));
        epic.setCreatedAt(rs.getObject("created_at", java.time.OffsetDateTime.class));
        epic.setUpdatedAt(rs.getObject("updated_at", java.time.OffsetDateTime.class));
        return epic;
    }
}
