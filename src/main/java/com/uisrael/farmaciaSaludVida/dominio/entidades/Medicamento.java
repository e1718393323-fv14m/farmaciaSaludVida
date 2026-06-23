package com.uisrael.farmaciaSaludVida.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Reglas de negocio:
 *  - Cada medicamento debe estar asociado a una categoria y a un laboratorio proveedor.
 *  - Un medicamento vencido no puede venderse.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Medicamento {
    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private LocalDate fechaVencimiento;
    private boolean requiereReceta;
    private Categoria categoria;
    private Laboratorio laboratorio;

    /** Regla: producto vencido no puede venderse. */
    public boolean estaVencido(LocalDate fechaReferencia) {
        return fechaVencimiento != null && fechaVencimiento.isBefore(fechaReferencia);
    }

    /** Validacion de invariantes del dominio. */
    public void validar() {
        if (categoria == null) {
            throw new IllegalStateException("El medicamento debe tener una categoria.");
        }
        if (laboratorio == null) {
            throw new IllegalStateException("El medicamento debe tener un laboratorio proveedor.");
        }
        if (precio == null || precio.signum() < 0) {
            throw new IllegalStateException("El precio del medicamento es invalido.");
        }
    }
}
