package com.uisrael.farmaciaSaludVida.presentacion.dto.request;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class DetallePedidoRequestDto {
    private Long medicamentoId;
    private int cantidad;
}
