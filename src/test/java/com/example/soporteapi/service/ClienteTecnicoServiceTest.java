package com.example.soporteapi.service;

import com.example.soporteapi.dto.ClienteDto;
import com.example.soporteapi.dto.TecnicoDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ClienteTecnicoServiceTest {

    private final SolicitudService service = new SolicitudServiceImpl();

    @Test
    void shouldCreateClienteAndTecnicoSeparately() {
        ClienteDto cliente = new ClienteDto();
        cliente.setNombre("Marta León");
        cliente.setEmail("marta@empresa.com");

        TecnicoDto tecnico = new TecnicoDto();
        tecnico.setNombre("Rafael Costa");
        tecnico.setEspecialidad("Seguridad");

        ClienteDto clienteCreado = service.crearCliente(cliente);
        TecnicoDto tecnicoCreado = service.crearTecnico(tecnico);

        assertNotNull(clienteCreado);
        assertNotNull(tecnicoCreado);
        assertEquals("Marta León", clienteCreado.getNombre());
        assertEquals("Rafael Costa", tecnicoCreado.getNombre());
    }
}
