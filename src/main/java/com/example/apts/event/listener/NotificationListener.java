package com.example.apts.event.listener;

import com.example.apts.event.MissionAssignedEvent;
import com.example.apts.service.NotificationService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private final NotificationService notificationService;

    public NotificationListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @EventListener
    public void onMissionAssigned(MissionAssignedEvent event) {
        notificationService.notify(
                event.getSoldier().getName(),
                "Yeni görev: " + event.getMission().getMissionName()
        );
    }
}
