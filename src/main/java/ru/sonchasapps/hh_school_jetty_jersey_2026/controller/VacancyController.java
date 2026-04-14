package ru.sonchasapps.hh_school_jetty_jersey_2026.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import ru.sonchasapps.hh_school_jetty_jersey_2026.dto.VacancyRequestDto;
import ru.sonchasapps.hh_school_jetty_jersey_2026.dto.VacancyResponseDto;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/vacancies")
public class VacancyController {

    private final List<VacancyRequestDto> storage = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    //получение всех вакансий
    @GetMapping
    public List<VacancyRequestDto> getAll() {
        return storage;
    }

    //получение одной вакансии по ID
    @GetMapping("/{id}")
    public VacancyRequestDto getById(@PathVariable Long id) {
        if (id <= 0 || id > storage.size()) {
            throw new RuntimeException("Vacancy not found");
        }
        return storage.get((int)(id - 1));
    }

    //создание вакансии с телом запроса
    @PostMapping
    public VacancyResponseDto create(@Valid @RequestBody VacancyRequestDto request) {
        storage.add(request);
        Long newId = idGenerator.getAndIncrement();

        return new VacancyResponseDto(
                newId,
                request.title(),
                "CREATED"
        );
    }
}
