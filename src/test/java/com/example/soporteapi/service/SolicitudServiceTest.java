package com.example.soporteapi.service;

import com.example.soporteapi.dto.ClienteDto;
import com.example.soporteapi.dto.SolicitudRequestDto;
import com.example.soporteapi.dto.SolicitudResponseDto;
import com.example.soporteapi.dto.TecnicoDto;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SolicitudServiceTest {

    private final SolicitudService service = new SolicitudServiceImpl();

    @Test
    void shouldCreateAndRetrieveSolicitud() {
        ClienteDto cliente = new ClienteDto();
        cliente.setNombre("Ana Torres");
        cliente.setEmail("ana@empresa.com");
        cliente.setTelefono("987654321");
        ClienteDto clienteCreado = service.crearCliente(cliente);

        TecnicoDto tecnico = new TecnicoDto();
        tecnico.setNombre("Luis Pérez");
        tecnico.setEspecialidad("Infraestructura");
        tecnico.setTelefono("912345678");
        TecnicoDto tecnicoCreado = service.crearTecnico(tecnico);

        SolicitudRequestDto solicitud = new SolicitudRequestDto();
        solicitud.setTitulo("Error de conexión");
        solicitud.setDescripcion("No se puede acceder al servidor");
        solicitud.setEstado("ABIERTA");
        solicitud.setPrioridad("ALTA");
        solicitud.setClienteId(clienteCreado.getId());
        solicitud.setTecnicoId(tecnicoCreado.getId());
        solicitud.setFechaInicio(LocalDate.of(2026, 7, 9));

        SolicitudResponseDto creada = service.crearSolicitud(solicitud);

        SolicitudRequestDto actualizacion = new SolicitudRequestDto();
        actualizacion.setTitulo("Error de conexión");
        actualizacion.setDescripcion("Se cerró y se reinstaló el servicio");
        actualizacion.setEstado("CERRADA");
        actualizacion.setPrioridad("ALTA");
        actualizacion.setClienteId(clienteCreado.getId());
        actualizacion.setTecnicoId(tecnicoCreado.getId());
        actualizacion.setFechaInicio(LocalDate.of(2026, 7, 9));

        SolicitudResponseDto actualizada = service.actualizarSolicitud(creada.getId(), actualizacion);

        assertNotNull(creada.getId());
        assertEquals("Error de conexión", actualizada.getTitulo());
        assertEquals(LocalDate.of(2026, 7, 9), actualizada.getFechaInicio());
        assertEquals("987654321", actualizada.getCliente().getTelefono());
        assertEquals("912345678", actualizada.getTecnico().getTelefono());
        assertEquals(1, service.listarSolicitudes().size());
    }
}
