package com.uisrael.farmaciaSaludVida.presentacion.dto;

import java.math.BigDecimal;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class DetallePedidoDTO {
    private Long medicamentoId;
    private String medicamentoNombre;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}
