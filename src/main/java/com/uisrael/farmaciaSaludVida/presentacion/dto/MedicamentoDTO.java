package com.uisrael.farmaciaSaludVida.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class MedicamentoDTO {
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
