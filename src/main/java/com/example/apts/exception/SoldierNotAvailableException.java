package com.example.apts.exception;

import com.example.apts.entity.MissionStatus;

public class SoldierNotAvailableException extends RuntimeException {
    public SoldierNotAvailableException(String name, MissionStatus status) {
        super(name + " şu anda müsait değil. Mevcut durum: " + status);
    }
}
