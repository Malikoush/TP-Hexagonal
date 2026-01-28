package com.example.tp_hexagonal.api;

import com.example.tp_hexagonal.app.LessonService;
import com.example.tp_hexagonal.domain.Lesson;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class LessonController {
    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @PostMapping("/themes/{themeId}/lessons")
    public ResponseEntity<?> create(@PathVariable Long themeId, @Valid @RequestBody LessonCreateRequest request) {
        // Validation manuelle
        if (request.getTitle() == null || request.getTitle().isBlank()) {
            ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
            pd.setTitle("Validation Error");
            pd.setProperty("errors", java.util.Map.of("title", "Title is required"));
            return ResponseEntity.badRequest().body(pd);
        }
        
        Lesson lesson = lessonService.createLesson(themeId, request.getTitle());
        return ResponseEntity.ok(lesson);
    }

    @GetMapping("/lessons")
    public ResponseEntity<List<Lesson>> getAll() {
        return ResponseEntity.ok(lessonService.getAllLessonsWithThemes());
    }
}
