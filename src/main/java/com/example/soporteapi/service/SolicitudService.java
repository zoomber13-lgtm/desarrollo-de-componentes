package com.example.soporteapi.service;

import com.example.soporteapi.dto.ClienteDto;
import com.example.soporteapi.dto.SolicitudRequestDto;
import com.example.soporteapi.dto.SolicitudResponseDto;
import com.example.soporteapi.dto.TecnicoDto;

import java.util.List;
import java.util.Optional;

public interface SolicitudService {
    SolicitudResponseDto crearSolicitud(SolicitudRequestDto solicitudDto);
    List<SolicitudResponseDto> listarSolicitudes();
    Optional<SolicitudResponseDto> obtenerSolicitudPorId(Long id);
    SolicitudResponseDto actualizarSolicitud(Long id, SolicitudRequestDto solicitudDto);
    void eliminarSolicitud(Long id);
    ClienteDto crearCliente(ClienteDto clienteDto);
    TecnicoDto crearTecnico(TecnicoDto tecnicoDto);
}
