package com.uisrael.farmaciaSaludVida.presentacion.mapeadores;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;
import com.uisrael.farmaciaSaludVida.presentacion.dto.ClienteDTO;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapeador {

    public Cliente aDominio(ClienteDTO dto) {
        return Cliente.builder()
                .id(dto.getId()).nombre(dto.getNombre()).identificacion(dto.getIdentificacion())
                .tipo(dto.getTipo()).email(dto.getEmail()).telefono(dto.getTelefono())
                .direccion(dto.getDireccion())
                .frecuenciaCompraMensual(dto.getFrecuenciaCompraMensual())
                .volumenCompraMensual(dto.getVolumenCompraMensual())
                .build();
    }

    public ClienteDTO aDTO(Cliente c) {
        return ClienteDTO.builder()
                .id(c.getId()).nombre(c.getNombre()).identificacion(c.getIdentificacion())
                .tipo(c.getTipo()).email(c.getEmail()).telefono(c.getTelefono())
                .direccion(c.getDireccion())
                .frecuenciaCompraMensual(c.getFrecuenciaCompraMensual())
                .volumenCompraMensual(c.getVolumenCompraMensual())
                .categoria(c.getCategoria())
                .build();
    }
}
