package com.jeetgr.todoapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Todo item returned from the API")
public class TodoResponse {

    @Schema(description = "Unique identifier", example = "1")
    private final Long id;

    @Schema(description = "Title of the todo", example = "Buy groceries")
    private final String title;

    @Schema(description = "Whether the todo is completed", example = "false")
    private final boolean completed;

    @Schema(description = "Timestamp when the todo was created")
    private final LocalDateTime createdAt;

    @Schema(description = "Timestamp when the todo was last updated")
    private final LocalDateTime updatedAt;

    public TodoResponse(Long id, String title, boolean completed,
                        LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.completed = completed;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
