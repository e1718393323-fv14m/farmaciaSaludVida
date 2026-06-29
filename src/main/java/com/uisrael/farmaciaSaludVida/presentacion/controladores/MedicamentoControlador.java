package com.uisrael.farmaciaSaludVida.presentacion.controladores;

import java.util.List;
import java.util.stream.Collectors;

import com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada.GestionarMedicamentoCasoUso;
import com.uisrael.farmaciaSaludVida.presentacion.dto.request.MedicamentoRequestDto;
import com.uisrael.farmaciaSaludVida.presentacion.dto.response.MedicamentoResponseDto;
import com.uisrael.farmaciaSaludVida.presentacion.mapeadores.IMedicamentoDtoMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoControlador {

    private final GestionarMedicamentoCasoUso casoUso;
    private final IMedicamentoDtoMapper mapper;

    public MedicamentoControlador(GestionarMedicamentoCasoUso casoUso, IMedicamentoDtoMapper mapper) {
        this.casoUso = casoUso;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<MedicamentoResponseDto> registrar(@RequestBody MedicamentoRequestDto dto) {
        var creado = casoUso.registrar(mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicamentoResponseDto> actualizar(@PathVariable Long id, @RequestBody MedicamentoRequestDto dto) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.actualizar(id, mapper.toDomain(dto))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicamentoResponseDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.obtener(id)));
    }

    @GetMapping
    public ResponseEntity<List<MedicamentoResponseDto>> listar() {
        return ResponseEntity.ok(casoUso.listar().stream().map(mapper::toResponseDto).collect(Collectors.toList()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        casoUso.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
