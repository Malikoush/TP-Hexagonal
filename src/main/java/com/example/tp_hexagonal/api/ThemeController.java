package com.example.tp_hexagonal.api;

import com.example.tp_hexagonal.app.ThemeService;
import com.example.tp_hexagonal.domain.Theme;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/themes")
public class ThemeController {
    private final ThemeService themeService;

    public ThemeController(ThemeService themeService) {
        this.themeService = themeService;
    }

    @PostMapping
    public ResponseEntity<Theme> create(@RequestBody ThemeCreateRequest request) {
        Theme theme = themeService.createTheme(request.name());
        return ResponseEntity.ok(theme); // DTO? Non, record simple
    }
}

// Record DTO input (Java 17+)
record ThemeCreateRequest(String name) {
}
