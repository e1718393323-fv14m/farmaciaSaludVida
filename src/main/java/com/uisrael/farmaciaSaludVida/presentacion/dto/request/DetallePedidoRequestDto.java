package com.uisrael.farmaciaSaludVida.presentacion.dto.request;

import lombok.*;

/** Linea de detalle que ENTRA al crear un pedido. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class DetallePedidoRequestDto {
    private Long medicamentoId;
    private int cantidad;
}
