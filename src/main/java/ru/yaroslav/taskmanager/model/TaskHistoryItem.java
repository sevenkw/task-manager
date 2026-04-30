package ru.yaroslav.taskmanager.model;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class TaskHistoryItem {
    private Long id;
    private TaskType taskType;
    private Long taskId;
    private OffsetDateTime viewedAt;
}
