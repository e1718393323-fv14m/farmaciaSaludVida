package com.uisrael.farmaciaSaludVida.presentacion.dto.request;

import com.uisrael.farmaciaSaludVida.dominio.entidades.EstadoPedido;
import lombok.*;

/** Datos que ENTRAN para cambiar el estado de un pedido. */
@Data @NoArgsConstructor @AllArgsConstructor
public class CambiarEstadoPedidoRequestDto {
    private EstadoPedido nuevoEstado;
}
