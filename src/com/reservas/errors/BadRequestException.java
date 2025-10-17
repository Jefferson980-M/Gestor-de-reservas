package com.reservas.errors;

/**
 * Excepción para errores de cliente (400).
 */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
