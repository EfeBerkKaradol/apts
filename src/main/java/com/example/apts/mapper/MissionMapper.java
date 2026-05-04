package com.example.apts.mapper;

import com.example.apts.dto.MissionDTO;
import com.example.apts.entity.Mission;
import org.springframework.stereotype.Component;

@Component
public class MissionMapper {

    public MissionDTO toDTO(Mission entity) {
        return new MissionDTO(
                entity.getId(),
                entity.getMissionName(),
                entity.getDescription(),
                entity.getSoldier().getId(),
                entity.getSoldier().getName(),
                entity.getMissionStatus(),
                entity.getAssignedAt()
        );
    }
}
