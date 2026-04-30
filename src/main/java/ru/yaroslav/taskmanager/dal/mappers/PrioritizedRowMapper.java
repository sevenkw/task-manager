package ru.yaroslav.taskmanager.dal.mappers;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import ru.yaroslav.taskmanager.model.PrioritizedItem;
import ru.yaroslav.taskmanager.model.TaskStatus;
import ru.yaroslav.taskmanager.model.TaskType;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class PrioritizedRowMapper implements RowMapper<PrioritizedItem> {
    @Nullable
    @Override
    public PrioritizedItem mapRow(ResultSet rs, int rowNum) throws SQLException {
        PrioritizedItem prioritizedItem = new PrioritizedItem();
        prioritizedItem.setTaskType(TaskType.valueOf(rs.getString("task_type")));
        prioritizedItem.setId(rs.getLong("id"));
        prioritizedItem.setTitle(rs.getString("title"));
        prioritizedItem.setDescription(rs.getString("description"));
        prioritizedItem.setStatus(TaskStatus.valueOf(rs.getString("status")));
        prioritizedItem.setStartTime(rs.getObject("start_time", java.time.OffsetDateTime.class));
        prioritizedItem.setDurationMinutes(rs.getObject("duration_minutes", Long.class));
        return prioritizedItem;
    }
}
