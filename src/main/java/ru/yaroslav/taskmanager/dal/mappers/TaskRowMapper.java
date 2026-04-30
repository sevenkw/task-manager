package ru.yaroslav.taskmanager.dal.mappers;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import ru.yaroslav.taskmanager.model.Task;
import ru.yaroslav.taskmanager.model.TaskStatus;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class TaskRowMapper implements RowMapper<Task> {

    @Nullable
    @Override
    public Task mapRow(ResultSet rs, int rowNum) throws SQLException {
        Task task = new Task();
        task.setId(rs.getLong("id"));
        task.setTitle(rs.getString("title"));
        task.setStatus(TaskStatus.valueOf(rs.getString("status")));
        task.setStartTime(rs.getObject("start_time", java.time.OffsetDateTime.class));
        task.setDurationMinutes(rs.getObject("duration_minutes", Long.class));
        task.setCreatedAt(rs.getObject("created_at", java.time.OffsetDateTime.class));
        task.setUpdatedAt(rs.getObject("updated_at", java.time.OffsetDateTime.class));
        return task;
    }
}
