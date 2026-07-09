package com.example.soporteapi.service;

import com.example.soporteapi.dto.ClienteDto;
import com.example.soporteapi.dto.SolicitudRequestDto;
import com.example.soporteapi.dto.SolicitudResponseDto;
import com.example.soporteapi.dto.TecnicoDto;
import com.example.soporteapi.model.Cliente;
import com.example.soporteapi.model.Solicitud;
import com.example.soporteapi.model.Tecnico;
import com.example.soporteapi.service.exception.EntityNotFoundException;
import com.example.soporteapi.service.exception.SolicitudNoEncontradaException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SolicitudServiceImpl implements SolicitudService {
    private final List<Solicitud> solicitudes = new ArrayList<>();
    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Tecnico> tecnicos = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public SolicitudResponseDto crearSolicitud(SolicitudRequestDto solicitudDto) {
        Solicitud solicitud = mapToEntity(solicitudDto);
        solicitud.setId(sequence.getAndIncrement());
        solicitudes.add(solicitud);
        return mapToResponseDto(solicitud);
    }

    @Override
    public List<SolicitudResponseDto> listarSolicitudes() {
        return solicitudes.stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public Optional<SolicitudResponseDto> obtenerSolicitudPorId(Long id) {
        return solicitudes.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .map(this::mapToResponseDto);
    }

    @Override
    public SolicitudResponseDto actualizarSolicitud(Long id, SolicitudRequestDto solicitudDto) {
        Solicitud existente = solicitudes.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new SolicitudNoEncontradaException(id));

        existente.setTitulo(solicitudDto.getTitulo());
        existente.setDescripcion(solicitudDto.getDescripcion());
        existente.setEstado(solicitudDto.getEstado());
        existente.setPrioridad(solicitudDto.getPrioridad());
        existente.setFechaInicio(solicitudDto.getFechaInicio());
        existente.setCliente(findClienteById(solicitudDto.getClienteId()));
        existente.setTecnico(findTecnicoById(solicitudDto.getTecnicoId()));
        return mapToResponseDto(existente);
    }

    @Override
    public void eliminarSolicitud(Long id) {
        Solicitud existente = solicitudes.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new SolicitudNoEncontradaException(id));
        solicitudes.remove(existente);
    }

    @Override
    public ClienteDto crearCliente(ClienteDto clienteDto) {
        Cliente cliente = new Cliente();
        cliente.setId(sequence.getAndIncrement());
        cliente.setNombre(clienteDto.getNombre());
        cliente.setEmail(clienteDto.getEmail());
        cliente.setTelefono(clienteDto.getTelefono());
        clientes.add(cliente);
        return mapToClienteDto(cliente);
    }

    @Override
    public TecnicoDto crearTecnico(TecnicoDto tecnicoDto) {
        Tecnico tecnico = new Tecnico();
        tecnico.setId(sequence.getAndIncrement());
        tecnico.setNombre(tecnicoDto.getNombre());
        tecnico.setEspecialidad(tecnicoDto.getEspecialidad());
        tecnico.setTelefono(tecnicoDto.getTelefono());
        tecnicos.add(tecnico);
        return mapToTecnicoDto(tecnico);
    }

    private Solicitud mapToEntity(SolicitudRequestDto solicitudDto) {
        Solicitud solicitud = new Solicitud();
        solicitud.setTitulo(solicitudDto.getTitulo());
        solicitud.setDescripcion(solicitudDto.getDescripcion());
        solicitud.setEstado(solicitudDto.getEstado());
        solicitud.setPrioridad(solicitudDto.getPrioridad());
        solicitud.setFechaInicio(solicitudDto.getFechaInicio());
        solicitud.setCliente(findClienteById(solicitudDto.getClienteId()));
        solicitud.setTecnico(findTecnicoById(solicitudDto.getTecnicoId()));
        return solicitud;
    }

    private Cliente findClienteById(Long clienteId) {
        return clientes.stream()
                .filter(c -> c.getId().equals(clienteId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Cliente", clienteId));
    }

    private Tecnico findTecnicoById(Long tecnicoId) {
        return tecnicos.stream()
                .filter(t -> t.getId().equals(tecnicoId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Tecnico", tecnicoId));
    }

    private SolicitudResponseDto mapToResponseDto(Solicitud solicitud) {
        SolicitudResponseDto dto = new SolicitudResponseDto();
        dto.setId(solicitud.getId());
        dto.setTitulo(solicitud.getTitulo());
        dto.setDescripcion(solicitud.getDescripcion());
        dto.setEstado(solicitud.getEstado());
        dto.setPrioridad(solicitud.getPrioridad());
        dto.setFechaInicio(solicitud.getFechaInicio());
        dto.setCliente(mapToClienteDto(solicitud.getCliente()));
        dto.setTecnico(mapToTecnicoDto(solicitud.getTecnico()));
        return dto;
    }

    private ClienteDto mapToClienteDto(Cliente cliente) {
        ClienteDto dto = new ClienteDto();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setEmail(cliente.getEmail());
        dto.setTelefono(cliente.getTelefono());
        return dto;
    }

    private TecnicoDto mapToTecnicoDto(Tecnico tecnico) {
        TecnicoDto dto = new TecnicoDto();
        dto.setId(tecnico.getId());
        dto.setNombre(tecnico.getNombre());
        dto.setEspecialidad(tecnico.getEspecialidad());
        dto.setTelefono(tecnico.getTelefono());
        return dto;
    }
}
