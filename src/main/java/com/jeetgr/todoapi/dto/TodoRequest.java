package com.jeetgr.todoapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request body for creating or updating a todo")
public class TodoRequest {

    @Schema(description = "Title of the todo", example = "Buy groceries")
    @NotBlank(message = "Title can not be blank")
    @Size(min = 1, max = 100, message = "Title must be between 1 to 100 characters")
    private String title;

    @Schema(description = "Completion status", example = "false")
    private boolean completed;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
