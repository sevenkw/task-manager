package ru.yaroslav.taskmanager.dal.mappers;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import ru.yaroslav.taskmanager.model.TaskHistoryItem;
import ru.yaroslav.taskmanager.model.TaskType;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class SystemRowMapper implements RowMapper<TaskHistoryItem> {

    @Nullable
    @Override
    public TaskHistoryItem mapRow(ResultSet rs, int rowNum) throws SQLException {
        TaskHistoryItem historyItem = new TaskHistoryItem();
        historyItem.setId(rs.getLong("id"));
        historyItem.setTaskType(TaskType.valueOf(rs.getString("task_type")));
        historyItem.setTaskId(rs.getLong("task_id"));
        historyItem.setViewedAt(rs.getObject("viewed_at", java.time.OffsetDateTime.class));
        return historyItem;
    }
}
