package com.example.apts.repository;

import com.example.apts.entity.Mission;
import com.example.apts.entity.MissionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MissionRepository extends JpaRepository<Mission, Long> {

    List<Mission> findBySoldierId(Long soldierId);

    List<Mission> findByMissionStatus(MissionStatus status);
}
