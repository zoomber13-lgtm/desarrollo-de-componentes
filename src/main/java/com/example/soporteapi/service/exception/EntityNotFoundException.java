package com.example.soporteapi.service.exception;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String entityName, Long id) {
        super(String.format("No se encontró %s con id %d", entityName, id));
    }
}
