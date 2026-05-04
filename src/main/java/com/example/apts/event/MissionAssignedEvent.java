package com.example.apts.event;

import com.example.apts.entity.Mission;
import com.example.apts.entity.Soldier;
import org.springframework.context.ApplicationEvent;

public class MissionAssignedEvent extends ApplicationEvent {

    private final Mission mission;
    private final Soldier soldier;

    public MissionAssignedEvent(Object source, Mission mission, Soldier soldier) {
        super(source);
        this.mission = mission;
        this.soldier = soldier;
    }

    public Mission getMission() { return mission; }
    public Soldier getSoldier() { return soldier; }
}
