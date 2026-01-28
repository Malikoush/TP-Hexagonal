package com.example.tp_hexagonal.api;

import jakarta.validation.constraints.NotBlank;

public class ThemeCreateRequestV2 { // ← V2
    @NotBlank(message = "Name is required")
    private String name;

    public ThemeCreateRequestV2() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String name() {
        return name;
    }
}
