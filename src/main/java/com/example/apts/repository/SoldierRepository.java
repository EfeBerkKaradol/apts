package com.example.apts.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.apts.entity.MissionStatus;
import com.example.apts.entity.Rank;
import com.example.apts.entity.Soldier;

public interface SoldierRepository extends JpaRepository<Soldier, Long> {

    List<Soldier> findByRank(Rank rank);

    List<Soldier> findByStatus(MissionStatus status);

    List<Soldier> findByCurrentUnit(String unit);

    Optional<Soldier> findBySicilNo(String sicilNo);

    List<Soldier> findByRankAndStatus(Rank rank, MissionStatus status);

    @Query("SELECT s FROM Soldier s WHERE s.status = 'AVAILABLE' AND s.rank >= :minRank")
    List<Soldier> findAvailableAboveRank(@Param("minRank") Rank rank);

}
