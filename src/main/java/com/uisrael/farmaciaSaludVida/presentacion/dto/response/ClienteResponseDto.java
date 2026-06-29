package com.uisrael.farmaciaSaludVida.presentacion.dto.response;

import com.uisrael.farmaciaSaludVida.dominio.entidades.CategoriaCliente;
import com.uisrael.farmaciaSaludVida.dominio.entidades.TipoCliente;
import lombok.*;

/** Datos que SALEN al consultar un cliente (incluye su clasificacion). */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ClienteResponseDto {
    private Long id;
    private String nombre;
    private String identificacion;
    private TipoCliente tipo;
    private String email;
    private String telefono;
    private String direccion;
    private int frecuenciaCompraMensual;
    private double volumenCompraMensual;
    private CategoriaCliente categoria;
}
