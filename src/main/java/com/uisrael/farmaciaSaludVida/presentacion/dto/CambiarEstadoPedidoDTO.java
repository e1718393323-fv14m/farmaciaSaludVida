package com.uisrael.farmaciaSaludVida.presentacion.dto;

import com.uisrael.farmaciaSaludVida.dominio.entidades.EstadoPedido;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class CambiarEstadoPedidoDTO {
    private EstadoPedido nuevoEstado;
}
