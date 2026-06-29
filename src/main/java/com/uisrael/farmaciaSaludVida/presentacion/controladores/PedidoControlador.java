package com.uisrael.farmaciaSaludVida.presentacion.controladores;

import java.util.List;
import java.util.stream.Collectors;

import com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada.GestionarPedidoCasoUso;
import com.uisrael.farmaciaSaludVida.presentacion.dto.request.CambiarEstadoPedidoRequestDto;
import com.uisrael.farmaciaSaludVida.presentacion.dto.request.PedidoRequestDto;
import com.uisrael.farmaciaSaludVida.presentacion.dto.response.PedidoResponseDto;
import com.uisrael.farmaciaSaludVida.presentacion.mapeadores.IPedidoDtoMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoControlador {

    private final GestionarPedidoCasoUso casoUso;
    private final IPedidoDtoMapper mapper;

    public PedidoControlador(GestionarPedidoCasoUso casoUso, IPedidoDtoMapper mapper) {
        this.casoUso = casoUso;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDto> crear(@RequestBody PedidoRequestDto dto) {
        var creado = casoUso.crear(mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(creado));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoResponseDto> cambiarEstado(@PathVariable Long id,
                                                           @RequestBody CambiarEstadoPedidoRequestDto dto) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.cambiarEstado(id, dto.getNuevoEstado())));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.obtener(id)));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDto>> listar() {
        return ResponseEntity.ok(casoUso.listar().stream().map(mapper::toResponseDto).collect(Collectors.toList()));
    }
}
