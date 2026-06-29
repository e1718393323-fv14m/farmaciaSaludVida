package com.uisrael.farmaciaSaludVida.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Categoria;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Laboratorio;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import com.uisrael.farmaciaSaludVida.presentacion.dto.request.MedicamentoRequestDto;
import com.uisrael.farmaciaSaludVida.presentacion.dto.response.MedicamentoResponseDto;

/** Mapeador de presentacion: DTO <-> Dominio para Medicamento (MapStruct, cuerpo a mano). */
@Mapper(componentModel = "spring")
public interface IMedicamentoDtoMapper {

    default Medicamento toDomain(MedicamentoRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return Medicamento.builder()
                .codigo(dto.getCodigo())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .fechaVencimiento(dto.getFechaVencimiento())
                .requiereReceta(dto.isRequiereReceta())
                .categoria(dto.getCategoriaId() == null ? null
                        : Categoria.builder().id(dto.getCategoriaId()).build())
                .laboratorio(dto.getLaboratorioId() == null ? null
                        : Laboratorio.builder().id(dto.getLaboratorioId()).build())
                .build();
    }

    default MedicamentoResponseDto toResponseDto(Medicamento m) {
        if (m == null) {
            return null;
        }
        return MedicamentoResponseDto.builder()
                .id(m.getId())
                .codigo(m.getCodigo())
                .nombre(m.getNombre())
                .descripcion(m.getDescripcion())
                .precio(m.getPrecio())
                .fechaVencimiento(m.getFechaVencimiento())
                .requiereReceta(m.isRequiereReceta())
                .categoriaId(m.getCategoria() == null ? null : m.getCategoria().getId())
                .categoriaNombre(m.getCategoria() == null ? null : m.getCategoria().getNombre())
                .laboratorioId(m.getLaboratorio() == null ? null : m.getLaboratorio().getId())
                .laboratorioNombre(m.getLaboratorio() == null ? null : m.getLaboratorio().getNombre())
                .build();
    }
}
