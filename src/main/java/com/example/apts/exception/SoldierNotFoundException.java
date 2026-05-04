package com.example.apts.exception;

public class SoldierNotFoundException extends RuntimeException {
    public SoldierNotFoundException(Long id) {
        super("Asker bulunamadı, ID: " + id);
    }
}
