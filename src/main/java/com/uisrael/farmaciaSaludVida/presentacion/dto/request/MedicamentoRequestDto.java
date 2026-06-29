package com.uisrael.farmaciaSaludVida.presentacion.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.*;

/** Datos que ENTRAN para crear/actualizar un medicamento. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class MedicamentoRequestDto {
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private LocalDate fechaVencimiento;
    private boolean requiereReceta;
    private Long categoriaId;
    private Long laboratorioId;
}
