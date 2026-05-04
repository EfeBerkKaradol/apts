package com.example.apts.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "missions")
@Getter
@Setter
@NoArgsConstructor
public class Mission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String missionName;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "soldier_id", nullable = false)
    private Soldier soldier;

    @Enumerated(EnumType.STRING)
    private MissionStatus missionStatus;

    private LocalDateTime assignedAt;
    private LocalDateTime completedAt;

    @PrePersist
    protected void onCreate() {
        this.assignedAt = LocalDateTime.now();
        this.missionStatus = MissionStatus.ON_MISSION;
    }
}
