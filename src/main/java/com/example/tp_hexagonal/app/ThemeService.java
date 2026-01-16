package com.example.tp_hexagonal.app;

import com.example.tp_hexagonal.domain.Theme;
import com.example.tp_hexagonal.infra.ThemeRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ThemeService {
    private final ThemeRepository themeRepository;

    public ThemeService(ThemeRepository themeRepository) {
        this.themeRepository = themeRepository;
    }

    public Theme createTheme(String name) {
        if (themeRepository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("Theme name must be unique");
        }
        Theme theme = new Theme(name);
        return themeRepository.save(theme);
    }

    public Optional<Theme> getTheme(Long id) {
        return themeRepository.findById(id);
    }
}
