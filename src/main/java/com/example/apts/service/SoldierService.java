package com.example.apts.service;

import com.example.apts.dto.CreateSoldierRequest;
import com.example.apts.dto.SoldierDTO;
import com.example.apts.dto.UpdateSoldierRequest;
import com.example.apts.entity.Rank;
import com.example.apts.entity.Soldier;
import com.example.apts.exception.DuplicateSicilException;
import com.example.apts.exception.SoldierNotFoundException;
import com.example.apts.mapper.SoldierMapper;
import com.example.apts.repository.SoldierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SoldierService {

    private final SoldierRepository repository;
    private final SoldierMapper mapper;

    public SoldierService(SoldierRepository repository, SoldierMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<SoldierDTO> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public SoldierDTO findById(Long id) {
        Soldier soldier = repository.findById(id)
                .orElseThrow(() -> new SoldierNotFoundException(id));
        return mapper.toDTO(soldier);
    }

    public List<SoldierDTO> findByRank(Rank rank) {
        return repository.findByRank(rank).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public SoldierDTO create(CreateSoldierRequest request) {
        // Business rule: sicil no unique olmalı
        repository.findBySicilNo(request.sicilNo())
                .ifPresent(s -> {
                    throw new DuplicateSicilException(request.sicilNo());
                });

        Soldier soldier = mapper.toEntity(request);
        Soldier saved = repository.save(soldier);
        return mapper.toDTO(saved);
    }

    public SoldierDTO update(Long id, UpdateSoldierRequest request) {
        Soldier soldier = repository.findById(id)
                .orElseThrow(() -> new SoldierNotFoundException(id));

        if (request.name() != null) soldier.setName(request.name());
        if (request.rank() != null) soldier.setRank(request.rank());
        if (request.currentUnit() != null) soldier.setCurrentUnit(request.currentUnit());

        Soldier updated = repository.save(soldier);
        return mapper.toDTO(updated);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new SoldierNotFoundException(id);
        }
        repository.deleteById(id);
    }
}

