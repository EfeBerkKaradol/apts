package com.example.apts.dto;

import com.example.apts.entity.MissionStatus;
import com.example.apts.entity.Rank;

import java.time.LocalDateTime;

public record SoldierDTO(
        Long id,
        String name,
        String sicilNo,
        Rank rank,
        MissionStatus status,
        String currentUnit,
        LocalDateTime enlistmentDate) {
}
