package ru.sonchasapps.hh_school_jetty_jersey_2026.dto;

public record VacancyRequestDto (
    String title,
    String description,
    Long salary,
    Boolean isActive
) {}