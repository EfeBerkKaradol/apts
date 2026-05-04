package com.example.apts.service;

import com.example.apts.dto.CreateMissionRequest;
import com.example.apts.dto.MissionDTO;
import com.example.apts.entity.Mission;
import com.example.apts.entity.MissionStatus;
import com.example.apts.entity.Soldier;
import com.example.apts.event.MissionAssignedEvent;
import com.example.apts.exception.SoldierNotAvailableException;
import com.example.apts.exception.SoldierNotFoundException;
import com.example.apts.mapper.MissionMapper;
import com.example.apts.repository.MissionRepository;
import com.example.apts.repository.SoldierRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MissionService {

    private final MissionRepository missionRepository;
    private final SoldierRepository soldierRepository;
    private final MissionMapper missionMapper;
    private final ApplicationEventPublisher eventPublisher;

    public MissionService(MissionRepository missionRepository,
                          SoldierRepository soldierRepository,
                          MissionMapper missionMapper,
                          ApplicationEventPublisher eventPublisher) {
        this.missionRepository = missionRepository;
        this.soldierRepository = soldierRepository;
        this.missionMapper = missionMapper;
        this.eventPublisher = eventPublisher;
    }

    public MissionDTO assignMission(CreateMissionRequest request) {
        Soldier soldier = soldierRepository.findById(request.soldierId())
                .orElseThrow(() -> new SoldierNotFoundException(request.soldierId()));

        // Business rule: müsait olmayan askere görev atanamaz
        if (soldier.getStatus() != MissionStatus.AVAILABLE) {
            throw new SoldierNotAvailableException(soldier.getName(), soldier.getStatus());
        }

        // Görev oluştur
        Mission mission = new Mission();
        mission.setMissionName(request.missionName());
        mission.setDescription(request.description());
        mission.setSoldier(soldier);

        // Askerin durumunu güncelle
        soldier.setStatus(MissionStatus.ON_MISSION);
        soldierRepository.save(soldier);

        Mission saved = missionRepository.save(mission);

        // EVENT YAYINLA — kim dinliyorsa o bilir
        eventPublisher.publishEvent(
                new MissionAssignedEvent(this, saved, soldier)
        );

        return missionMapper.toDTO(saved);
    }

    public List<MissionDTO> findBySoldier(Long soldierId) {
        return missionRepository.findBySoldierId(soldierId).stream()
                .map(missionMapper::toDTO)
                .collect(Collectors.toList());
    }
}
