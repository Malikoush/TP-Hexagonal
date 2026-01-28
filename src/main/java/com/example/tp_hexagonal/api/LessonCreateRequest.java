package com.example.tp_hexagonal.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LessonCreateRequest {

    @NotNull(message = "Title cannot be null")
    @NotBlank(message = "Title is required")
    private String title;

    public LessonCreateRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
