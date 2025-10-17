package com.reservas.errors;

/**
 * Excepción para errores de acceso a datos (checked exception).
 */
public class DataAccessException extends Exception {
    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
