package com.example.apts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateMissionRequest(
        @NotBlank(message = "Görev adı boş olamaz")
        String missionName,

        String description,

        @NotNull(message = "Asker ID belirtilmeli")
        Long soldierId
) {}
