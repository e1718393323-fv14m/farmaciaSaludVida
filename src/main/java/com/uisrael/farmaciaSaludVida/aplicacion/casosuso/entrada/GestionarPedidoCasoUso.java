package com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmaciaSaludVida.dominio.entidades.EstadoPedido;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Pedido;

public interface GestionarPedidoCasoUso {
    /**
     * Crea un pedido validando que cada medicamento no este vencido y que
     * exista disponibilidad de stock en la farmacia. Descuenta el inventario.
     */
    Pedido crear(Pedido pedido);
    Pedido cambiarEstado(Long pedidoId, EstadoPedido nuevoEstado);
    Pedido obtener(Long id);
    List<Pedido> listar();
}
