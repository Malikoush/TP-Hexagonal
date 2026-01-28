package com.example.tp_hexagonal.app;

import com.example.tp_hexagonal.exception.NotFoundException;
import com.example.tp_hexagonal.domain.Lesson;
import com.example.tp_hexagonal.infra.LessonRepository;
import com.example.tp_hexagonal.infra.ThemeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LessonService {
    private final LessonRepository lessonRepository;
    private final ThemeRepository themeRepository;

    public LessonService(LessonRepository lessonRepository, ThemeRepository themeRepository) {
        this.lessonRepository = lessonRepository;
        this.themeRepository = themeRepository;
    }

    public Lesson createLesson(Long themeId, String title) {
        var theme = themeRepository.findById(themeId)
                .orElseThrow(() -> new NotFoundException("Theme not found"));
        Lesson lesson = new Lesson(title);
        lesson.setTheme(theme);
        return lessonRepository.save(lesson);
    }

    public List<Lesson> getAllLessonsWithThemes() {
        return lessonRepository.findAllWithTheme(); // 1 requête !
    }
}
