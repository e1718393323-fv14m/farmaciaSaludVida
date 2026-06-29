package com.uisrael.farmaciaSaludVida.aplicacion.casosuso.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada.GestionarPedidoCasoUso;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IInventarioRepositorio;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IMedicamentoRepositorio;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IPedidoRepositorio;
import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.EstadoPedidoInvalidoException;
import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.MedicamentoVencidoException;
import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.StockInsuficienteException;
import com.uisrael.farmaciaSaludVida.dominio.entidades.DetallePedido;
import com.uisrael.farmaciaSaludVida.dominio.entidades.EstadoPedido;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Inventario;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Pedido;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GestionarPedidoServicio implements GestionarPedidoCasoUso {

    private final IPedidoRepositorio pedidoRepositorio;
    private final IMedicamentoRepositorio medicamentoRepositorio;
    private final IInventarioRepositorio inventarioRepositorio;

    public GestionarPedidoServicio(IPedidoRepositorio pedidoRepositorio,
                                   IMedicamentoRepositorio medicamentoRepositorio,
                                   IInventarioRepositorio inventarioRepositorio) {
        this.pedidoRepositorio = pedidoRepositorio;
        this.medicamentoRepositorio = medicamentoRepositorio;
        this.inventarioRepositorio = inventarioRepositorio;
    }

    @Override
    @Transactional
    public Pedido crear(Pedido pedido) {
        if (pedido.getFarmacia() == null || pedido.getFarmacia().getId() == null) {
            throw new RecursoNoEncontradoException("El pedido debe indicar la farmacia que lo atiende.");
        }
        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            throw new EstadoPedidoInvalidoException("El pedido no contiene detalles.");
        }

        Long farmaciaId = pedido.getFarmacia().getId();
        LocalDate hoy = LocalDate.now();

        for (DetallePedido detalle : pedido.getDetalles()) {
            Long medicamentoId = detalle.getMedicamento().getId();

            // 1) El medicamento debe existir
            Medicamento medicamento = medicamentoRepositorio.buscarPorId(medicamentoId)
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Medicamento no encontrado: " + medicamentoId));

            // 2) Regla: no se puede vender un producto vencido
            if (medicamento.estaVencido(hoy)) {
                throw new MedicamentoVencidoException(
                        "El medicamento " + medicamento.getNombre() + " esta vencido y no puede venderse.");
            }

            // 3) Regla: debe existir disponibilidad en el stock de esa farmacia
            Inventario inventario = inventarioRepositorio
                    .buscarPorFarmaciaYMedicamento(farmaciaId, medicamentoId)
                    .orElseThrow(() -> new StockInsuficienteException(
                            "No hay inventario de " + medicamento.getNombre() + " en la farmacia."));

            if (!inventario.hayDisponibilidad(detalle.getCantidad())) {
                throw new StockInsuficienteException(
                        "Stock insuficiente de " + medicamento.getNombre()
                                + " (disponible: " + inventario.getCantidad() + ").");
            }

            // 4) Descontar y congelar precio unitario
            inventario.descontar(detalle.getCantidad());
            inventarioRepositorio.guardar(inventario);
            detalle.setPrecioUnitario(medicamento.getPrecio());
            detalle.setMedicamento(medicamento);
        }

        pedido.setEstado(EstadoPedido.PENDIENTE);
        pedido.setFecha(LocalDateTime.now());
        if (pedido.getCodigo() == null) {
            pedido.setCodigo("PED-" + System.currentTimeMillis());
        }
        return pedidoRepositorio.guardar(pedido);
    }

    @Override
    @Transactional
    public Pedido cambiarEstado(Long pedidoId, EstadoPedido nuevoEstado) {
        Pedido pedido = obtener(pedidoId);
        pedido.avanzarEstado(nuevoEstado); // valida la maquina de estados
        return pedidoRepositorio.guardar(pedido);
    }

    @Override
    public Pedido obtener(Long id) {
        return pedidoRepositorio.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Pedido no encontrado: " + id));
    }

    @Override
    public List<Pedido> listar() {
        return pedidoRepositorio.listar();
    }
}
