package com.uisrael.farmaciaSaludVida.presentacion.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.uisrael.farmaciaSaludVida.dominio.entidades.EstadoPedido;
import lombok.*;

/** Datos que SALEN al consultar un pedido (con total y estado). */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class PedidoResponseDto {
    private Long id;
    private String codigo;
    private Long clienteId;
    private String clienteNombre;
    private Long farmaciaId;
    private LocalDateTime fecha;
    private EstadoPedido estado;
    private BigDecimal total;
    @Builder.Default
    private List<DetallePedidoResponseDto> detalles = new ArrayList<>();
}
