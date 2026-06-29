package com.uisrael.farmaciaSaludVida.presentacion.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.*;

/** Datos que SALEN al consultar un medicamento. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class MedicamentoResponseDto {
    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private LocalDate fechaVencimiento;
    private boolean requiereReceta;
    private Long categoriaId;
    private String categoriaNombre;
    private Long laboratorioId;
    private String laboratorioNombre;
}
