package com.example.tp_hexagonal.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ThemeCreateRequest {
    @NotNull(message = "Name cannot be null")
    @NotBlank(message = "Name is required")
    private String name;

    public ThemeCreateRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}