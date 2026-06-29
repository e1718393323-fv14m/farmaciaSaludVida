package com.uisrael.farmaciaSaludVida.presentacion.dto.request;

import java.util.ArrayList;
import java.util.List;

import lombok.*;

/** Datos que ENTRAN para crear un pedido. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class PedidoRequestDto {
    private String codigo;
    private Long clienteId;
    private Long farmaciaId;
    @Builder.Default
    private List<DetallePedidoRequestDto> detalles = new ArrayList<>();
}
