package com.uisrael.farmaciaSaludVida.presentacion.controladores;

import java.util.List;
import java.util.stream.Collectors;

import com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada.GestionarClienteCasoUso;
import com.uisrael.farmaciaSaludVida.presentacion.dto.request.ClienteRequestDto;
import com.uisrael.farmaciaSaludVida.presentacion.dto.response.ClienteResponseDto;
import com.uisrael.farmaciaSaludVida.presentacion.mapeadores.IClienteDtoMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
public class ClienteControlador {

    private final GestionarClienteCasoUso casoUso;
    private final IClienteDtoMapper mapper;

    public ClienteControlador(GestionarClienteCasoUso casoUso, IClienteDtoMapper mapper) {
        this.casoUso = casoUso;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDto> registrar(@RequestBody ClienteRequestDto dto) {
        var creado = casoUso.registrar(mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(creado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.obtener(id)));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDto>> listar() {
        return ResponseEntity.ok(casoUso.listar().stream().map(mapper::toResponseDto).collect(Collectors.toList()));
    }
}
