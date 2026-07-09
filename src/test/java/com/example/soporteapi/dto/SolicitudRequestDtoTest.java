package com.example.soporteapi.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SolicitudRequestDtoTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void shouldRejectInvalidSolicitudRequest() {
        SolicitudRequestDto dto = new SolicitudRequestDto();
        dto.setTitulo("E");
        dto.setDescripcion("abc");
        dto.setEstado("PENDIENTE");
        dto.setPrioridad("BAJA");

        dto.setClienteId(null);
        dto.setTecnicoId(null);
        dto.setFechaInicio(null);

        Set<ConstraintViolation<SolicitudRequestDto>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("titulo")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("estado")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().contains("cliente")));
    }
}
