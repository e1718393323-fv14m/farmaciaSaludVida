package com.uisrael.farmaciaSaludVida.dominio.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Reglas de negocio:
 *  - Cada farmacia maneja su propio stock (clave farmacia + medicamento).
 *  - No se puede vender un producto sin disponibilidad en inventario.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Inventario {
    private Long id;
    private Farmacia farmacia;
    private Medicamento medicamento;
    private int cantidad;
    private int stockMinimo;

    public boolean hayDisponibilidad(int solicitada) {
        return cantidad >= solicitada;
    }

    public void descontar(int solicitada) {
        if (!hayDisponibilidad(solicitada)) {
            throw new IllegalStateException("Stock insuficiente para el medicamento solicitado.");
        }
        this.cantidad -= solicitada;
    }

    public void reponer(int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Las unidades a reponer deben ser positivas.");
        }
        this.cantidad += unidades;
    }

    public boolean bajoStockMinimo() {
        return cantidad <= stockMinimo;
    }
}
