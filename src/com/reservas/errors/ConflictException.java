package com.reservas.errors;

/**
 * Excepción para conflictos de negocio (409).
 */
public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
