package com.uisrael.farmaciaSaludVida.dominio.entidades;

/**
 * Clasificacion del cliente segun frecuencia y volumen de compra.
 * Regla de negocio: los clientes se clasifican automaticamente.
 */
public enum CategoriaCliente {
    NUEVO,
    REGULAR,
    FRECUENTE,
    PREFERENCIAL
}
