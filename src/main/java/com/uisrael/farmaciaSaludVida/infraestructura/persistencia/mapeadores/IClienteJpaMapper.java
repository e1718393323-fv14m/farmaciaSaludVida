package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.ClienteEntity;

/** Mapeador JPA <-> Dominio para Cliente (MapStruct, cuerpo a mano). */
@Mapper(componentModel = "spring")
public interface IClienteJpaMapper {

    default Cliente toDomain(ClienteEntity e) {
        if (e == null) {
            return null;
        }
        return Cliente.builder()
                .id(e.getId())
                .nombre(e.getNombre())
                .identificacion(e.getIdentificacion())
                .tipo(e.getTipo())
                .email(e.getEmail())
                .telefono(e.getTelefono())
                .direccion(e.getDireccion())
                .frecuenciaCompraMensual(e.getFrecuenciaCompraMensual())
                .volumenCompraMensual(e.getVolumenCompraMensual())
                .categoria(e.getCategoria())
                .build();
    }

    default ClienteEntity toEntity(Cliente c) {
        if (c == null) {
            return null;
        }
        return ClienteEntity.builder()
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
