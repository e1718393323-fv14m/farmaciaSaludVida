package com.uisrael.farmaciaSaludVida.dominio.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Farmacia {
    private Long id;
    private String nombre;
    private String direccion;
    private String ciudad;
    private String zona;
    private String telefono;
}
