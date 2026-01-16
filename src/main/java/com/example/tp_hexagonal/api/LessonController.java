package com.example.tp_hexagonal.api;

import com.example.tp_hexagonal.app.LessonService;
import com.example.tp_hexagonal.domain.Lesson;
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
    public ResponseEntity<Lesson> create(@PathVariable Long themeId, @RequestBody LessonCreateRequest request) {
        Lesson lesson = lessonService.createLesson(themeId, request.title());
        return ResponseEntity.ok(lesson);
    }

    @GetMapping("/lessons")
    public ResponseEntity<List<Lesson>> getAll() {
        return ResponseEntity.ok(lessonService.getAllLessonsWithThemes());
    }
}

record LessonCreateRequest(String title) {
}
