package com.example.soporteapi.controller;

import com.example.soporteapi.dto.ClienteDto;
import com.example.soporteapi.dto.SolicitudRequestDto;
import com.example.soporteapi.dto.SolicitudResponseDto;
import com.example.soporteapi.dto.TecnicoDto;
import com.example.soporteapi.service.SolicitudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {
    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @GetMapping
    public List<SolicitudResponseDto> listar() {
        return solicitudService.listarSolicitudes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudResponseDto> obtenerPorId(@PathVariable Long id) {
        return solicitudService.obtenerSolicitudPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SolicitudResponseDto> crear(@Valid @RequestBody SolicitudRequestDto solicitudDto) {
        SolicitudResponseDto creada = solicitudService.crearSolicitud(solicitudDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitudResponseDto> actualizar(@PathVariable Long id, @Valid @RequestBody SolicitudRequestDto solicitudDto) {
        return ResponseEntity.ok(solicitudService.actualizarSolicitud(id, solicitudDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        solicitudService.eliminarSolicitud(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/clientes")
    public ResponseEntity<ClienteDto> crearCliente(@Valid @RequestBody ClienteDto clienteDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitudService.crearCliente(clienteDto));
    }

    @PostMapping("/tecnicos")
    public ResponseEntity<TecnicoDto> crearTecnico(@Valid @RequestBody TecnicoDto tecnicoDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitudService.crearTecnico(tecnicoDto));
    }
}
