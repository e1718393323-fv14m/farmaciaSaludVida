package com.uisrael.farmaciaSaludVida.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
