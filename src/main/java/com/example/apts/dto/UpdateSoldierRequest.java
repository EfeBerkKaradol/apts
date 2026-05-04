package com.example.apts.dto;

import com.example.apts.entity.Rank;

public record UpdateSoldierRequest(
        String name,
        Rank rank,
        String currentUnit
) {}

