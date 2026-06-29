package com.uisrael.farmaciaSaludVida.presentacion.dto.request;

import com.uisrael.farmaciaSaludVida.dominio.entidades.TipoCliente;
import lombok.*;

/** Datos que ENTRAN para registrar un cliente. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ClienteRequestDto {
    private String nombre;
    private String identificacion;
    private TipoCliente tipo;
    private String email;
    private String telefono;
    private String direccion;
    private int frecuenciaCompraMensual;
    private double volumenCompraMensual;
}
