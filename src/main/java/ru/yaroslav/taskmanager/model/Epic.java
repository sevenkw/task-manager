package ru.yaroslav.taskmanager.model;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class Epic {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private OffsetDateTime startTime;
    private Long durationMinutes;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
