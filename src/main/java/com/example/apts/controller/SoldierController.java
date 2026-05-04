package com.example.apts.controller;

import com.example.apts.dto.CreateSoldierRequest;
import com.example.apts.dto.SoldierDTO;
import com.example.apts.dto.UpdateSoldierRequest;
import com.example.apts.entity.Rank;
import com.example.apts.service.SoldierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/soldiers")
public class SoldierController {

    private final SoldierService soldierService;

    public SoldierController(SoldierService soldierService) {
        this.soldierService = soldierService;
    }

    @GetMapping
    public ResponseEntity<List<SoldierDTO>> getAll() {
        return ResponseEntity.ok(soldierService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoldierDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(soldierService.findById(id));
    }

    @GetMapping("/rank/{rank}")
    public ResponseEntity<List<SoldierDTO>> getByRank(@PathVariable Rank rank) {
        return ResponseEntity.ok(soldierService.findByRank(rank));
    }

    @PostMapping
    public ResponseEntity<SoldierDTO> create(
            @Valid @RequestBody CreateSoldierRequest request) {
        SoldierDTO created = soldierService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SoldierDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateSoldierRequest request) {
        return ResponseEntity.ok(soldierService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        soldierService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
