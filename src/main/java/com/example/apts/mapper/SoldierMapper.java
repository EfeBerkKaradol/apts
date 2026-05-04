package com.example.apts.mapper;

import com.example.apts.dto.CreateSoldierRequest;
import com.example.apts.dto.SoldierDTO;
import com.example.apts.entity.Soldier;
import org.springframework.stereotype.Component;

@Component
public class SoldierMapper {

    public SoldierDTO toDTO(Soldier entity) {
        return new SoldierDTO(
                entity.getId(),
                entity.getName(),
                entity.getSicilNo(),
                entity.getRank(),
                entity.getStatus(),
                entity.getCurrentUnit(),
                entity.getEnlistmentDate()
        );
    }

    public Soldier toEntity(CreateSoldierRequest request) {
        Soldier soldier = new Soldier();
        soldier.setName(request.name());
        soldier.setSicilNo(request.sicilNo());
        soldier.setRank(request.rank());
        soldier.setCurrentUnit(request.currentUnit());
        return soldier;
    }
}
