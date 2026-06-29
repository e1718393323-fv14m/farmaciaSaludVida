package com.uisrael.farmaciaSaludVida.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;
import com.uisrael.farmaciaSaludVida.presentacion.dto.request.ClienteRequestDto;
import com.uisrael.farmaciaSaludVida.presentacion.dto.response.ClienteResponseDto;

/** Mapeador de presentacion: DTO <-> Dominio para Cliente (MapStruct, cuerpo a mano). */
@Mapper(componentModel = "spring")
public interface IClienteDtoMapper {

    default Cliente toDomain(ClienteRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return Cliente.builder()
                .nombre(dto.getNombre())
                .identificacion(dto.getIdentificacion())
                .tipo(dto.getTipo())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .direccion(dto.getDireccion())
                .frecuenciaCompraMensual(dto.getFrecuenciaCompraMensual())
                .volumenCompraMensual(dto.getVolumenCompraMensual())
                .build();
    }

    default ClienteResponseDto toResponseDto(Cliente c) {
        if (c == null) {
            return null;
        }
        return ClienteResponseDto.builder()
                .id(c.getId())
                .nombre(c.getNombre())
                .identificacion(c.getIdentificacion())
                .tipo(c.getTipo())
                .email(c.getEmail())
                .telefono(c.getTelefono())
                .direccion(c.getDireccion())
                .frecuenciaCompraMensual(c.getFrecuenciaCompraMensual())
                .volumenCompraMensual(c.getVolumenCompraMensual())
                .categoria(c.getCategoria())
                .build();
    }
}
