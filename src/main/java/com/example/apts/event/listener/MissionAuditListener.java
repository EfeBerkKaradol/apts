package com.example.apts.event.listener;

import com.example.apts.event.MissionAssignedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class MissionAuditListener {

    private static final Logger log = LoggerFactory.getLogger(MissionAuditListener.class);

    @EventListener
    public void onMissionAssigned(MissionAssignedEvent event) {
        log.info("[AUDIT] Görev atandı: {} → {} (Sicil: {})",
                event.getMission().getMissionName(),
                event.getSoldier().getName(),
                event.getSoldier().getSicilNo());
    }
}