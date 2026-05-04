package com.example.apts.dto;

import com.example.apts.entity.MissionStatus;

import java.time.LocalDateTime;

public record MissionDTO(
        Long id,
        String missionName,
        String description,
        Long soldierId,
        String soldierName,
        MissionStatus missionStatus,
        LocalDateTime assignedAt
) {}
