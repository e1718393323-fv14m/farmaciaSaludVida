package com.uisrael.farmaciaSaludVida.presentacion.dto.request;

import com.uisrael.farmaciaSaludVida.dominio.entidades.EstadoPedido;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class CambiarEstadoPedidoRequestDto {
    private EstadoPedido nuevoEstado;
}
