package com.uisrael.farmaciaSaludVida.dominio.entidades;

/**
 * Niveles de acceso del sistema. Cada usuario opera solo segun su rol.
 */
public enum Rol {
    ADMINISTRADOR,
    VENDEDOR,
    RESPONSABLE_FARMACIA,
    PERSONAL_DISTRIBUCION
}
