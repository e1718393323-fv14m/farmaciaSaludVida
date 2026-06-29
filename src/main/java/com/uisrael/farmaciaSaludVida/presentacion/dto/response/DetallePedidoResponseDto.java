package com.uisrael.farmaciaSaludVida.presentacion.dto.response;

import java.math.BigDecimal;

import lombok.*;

/** Linea de detalle que SALE al consultar un pedido (con subtotal calculado). */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class DetallePedidoResponseDto {
    private Long medicamentoId;
    private String medicamentoNombre;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}
