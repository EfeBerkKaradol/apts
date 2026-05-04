package com.example.apts.controller;

import com.example.apts.dto.CreateMissionRequest;
import com.example.apts.dto.MissionDTO;
import com.example.apts.service.MissionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/missions")
public class MissionController {

    private final MissionService missionService;

    public MissionController(MissionService missionService) {
        this.missionService = missionService;
    }

    @PostMapping
    public ResponseEntity<MissionDTO> assign(
            @Valid @RequestBody CreateMissionRequest request) {
        MissionDTO created = missionService.assignMission(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/soldier/{soldierId}")
    public ResponseEntity<List<MissionDTO>> getBySoldier(
            @PathVariable Long soldierId) {
        return ResponseEntity.ok(missionService.findBySoldier(soldierId));
    }
}
