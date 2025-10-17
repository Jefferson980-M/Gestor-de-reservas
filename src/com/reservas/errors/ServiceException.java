package com.reservas.errors;

/**
 * Excepción para errores internos del servicio (500).
 */
public class ServiceException extends RuntimeException {
    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
