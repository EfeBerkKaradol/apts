package com.example.apts.entity;

import java.time.LocalDateTime;

import jakarta.annotation.PreDestroy;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "soldiers")
@Getter
@Setter
@NoArgsConstructor
public class Soldier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "sicilNo", nullable = false, unique = true)
    private String sicilNo;

    @Enumerated(EnumType.STRING)
    private Rank rank;

    @Enumerated(EnumType.STRING)
    private MissionStatus status;

    private String currentUnit;

    @Column(updatable = false)
    private LocalDateTime enlistmentDate;

    @PrePersist
    protected void onCreate() {
        enlistmentDate = LocalDateTime.now();
        if (this.status == null) {
            this.status = MissionStatus.AVAILABLE;
        }
    }
}
