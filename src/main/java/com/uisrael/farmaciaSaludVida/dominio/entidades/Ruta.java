package com.uisrael.farmaciaSaludVida.dominio.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Regla de negocio: la asignacion de rutas considera la ubicacion del cliente,
 * la capacidad del vehiculo y la disponibilidad del personal encargado.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ruta {
    private Long id;
    private String codigo;
    private LocalDate fecha;
    private String zonaDestino;
    private Vehiculo vehiculo;
    private Empleado repartidor;
    @Builder.Default
    private List<Pedido> pedidos = new ArrayList<>();

    public boolean puedeAsignar(Pedido pedido) {
        if (vehiculo == null || repartidor == null) {
            return false;
        }
        boolean hayCupo = pedidos.size() < vehiculo.getCapacidadPedidos();
        boolean recursosDisponibles = vehiculo.isDisponible() && repartidor.isDisponible();
        boolean mismaZona = zonaDestino == null
                || pedido.getCliente() == null
                || zonaDestino.equalsIgnoreCase(pedido.getCliente().getDireccion());
        return hayCupo && recursosDisponibles && mismaZona;
    }

    public void asignar(Pedido pedido) {
        if (!puedeAsignar(pedido)) {
            throw new IllegalStateException(
                    "No se puede asignar el pedido a la ruta (capacidad/disponibilidad/zona).");
        }
        pedidos.add(pedido);
    }
}
