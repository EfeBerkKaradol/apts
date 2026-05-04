package com.example.apts.exception;

public class DuplicateSicilException extends RuntimeException {
    public DuplicateSicilException(String sicilNo) {
        super("Bu sicil numarası zaten kayıtlı: " + sicilNo);
    }
}
