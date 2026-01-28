package com.example.tp_hexagonal.api;

import com.example.tp_hexagonal.app.ThemeService;
import com.example.tp_hexagonal.domain.Theme;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/themes")
public class ThemeController {
    private final ThemeService themeService;

    public ThemeController(ThemeService themeService) {
        this.themeService = themeService;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ThemeCreateRequest request) {
        // Validation manuelle
        if (request.getName() == null || request.getName().isBlank()) {
            ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
            pd.setTitle("Validation Error");
            pd.setProperty("errors", java.util.Map.of("name", "Name is required"));
            return ResponseEntity.badRequest().body(pd);
        }
        
        System.out.println("🔥 NOM REÇU : '" + request.getName() + "'");
        Theme theme = themeService.createTheme(request.getName());
        return ResponseEntity.ok(theme);
    }
}
