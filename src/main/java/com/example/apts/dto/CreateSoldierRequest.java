package com.example.apts.dto;

import com.example.apts.entity.Rank;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateSoldierRequest(
        @NotBlank(message = "İsim boş olamaz")
        String name,

        @NotBlank(message = "Sicil no boş olamaz")
        String sicilNo,

        @NotNull(message = "Rütbe belirtilmeli")
        Rank rank,

        String currentUnit
) {}


