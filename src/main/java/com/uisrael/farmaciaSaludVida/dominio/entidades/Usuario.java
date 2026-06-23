package com.uisrael.farmaciaSaludVida.dominio.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Regla de negocio: usuarios con diferentes niveles de acceso segun su rol.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    private Long id;
    private String username;
    private String password;
    private String email;
    private Rol rol;
    private boolean activo;
    private Farmacia farmacia;
}
