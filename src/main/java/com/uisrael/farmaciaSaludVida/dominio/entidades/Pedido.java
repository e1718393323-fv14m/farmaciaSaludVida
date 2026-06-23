package com.uisrael.farmaciaSaludVida.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Regla de negocio: los pedidos pasan por estados definidos antes de ser entregados.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
    private Long id;
    private String codigo;
    private Cliente cliente;
    private Farmacia farmacia;
    private LocalDateTime fecha;
    private EstadoPedido estado;
    @Builder.Default
    private List<DetallePedido> detalles = new ArrayList<>();

    public BigDecimal calcularTotal() {
        return detalles.stream()
                .map(DetallePedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /** Aplica una transicion de estado validando la maquina de estados. */
    public void avanzarEstado(EstadoPedido nuevoEstado) {
        if (estado == null) {
            estado = EstadoPedido.PENDIENTE;
        }
        if (!estado.puedeTransicionarA(nuevoEstado)) {
            throw new IllegalStateException(
                    "Transicion invalida de " + estado + " a " + nuevoEstado);
        }
        this.estado = nuevoEstado;
    }
}
