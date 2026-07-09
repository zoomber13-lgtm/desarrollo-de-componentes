package com.example.soporteapi.service.exception;

public class SolicitudNoEncontradaException extends RuntimeException {
    public SolicitudNoEncontradaException(Long id) {
        super("No se encontró la solicitud con id " + id);
    }
}
