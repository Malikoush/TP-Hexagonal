package com.example.tp_hexagonal.infra;

import com.example.tp_hexagonal.domain.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    @Query("SELECT l FROM Lesson l LEFT JOIN FETCH l.theme")
    List<Lesson> findAllWithTheme();

    List<Lesson> findByThemeId(Long themeId);
}
