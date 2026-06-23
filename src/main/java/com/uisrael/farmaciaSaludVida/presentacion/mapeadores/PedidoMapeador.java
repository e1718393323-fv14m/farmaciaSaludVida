package com.uisrael.farmaciaSaludVida.presentacion.mapeadores;

import java.util.stream.Collectors;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;
import com.uisrael.farmaciaSaludVida.dominio.entidades.DetallePedido;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Farmacia;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Pedido;
import com.uisrael.farmaciaSaludVida.presentacion.dto.DetallePedidoDTO;
import com.uisrael.farmaciaSaludVida.presentacion.dto.PedidoDTO;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapeador {

    public Pedido aDominio(PedidoDTO dto) {
        Pedido pedido = Pedido.builder()
                .id(dto.getId())
                .codigo(dto.getCodigo())
                .cliente(Cliente.builder().id(dto.getClienteId()).build())
                .farmacia(Farmacia.builder().id(dto.getFarmaciaId()).build())
                .build();
        pedido.setDetalles(dto.getDetalles().stream()
                .map(d -> DetallePedido.builder()
                        .medicamento(Medicamento.builder().id(d.getMedicamentoId()).build())
                        .cantidad(d.getCantidad())
                        .build())
                .collect(Collectors.toList()));
        return pedido;
    }

    public PedidoDTO aDTO(Pedido p) {
        return PedidoDTO.builder()
                .id(p.getId())
                .codigo(p.getCodigo())
                .clienteId(p.getCliente() == null ? null : p.getCliente().getId())
                .clienteNombre(p.getCliente() == null ? null : p.getCliente().getNombre())
                .farmaciaId(p.getFarmacia() == null ? null : p.getFarmacia().getId())
                .fecha(p.getFecha())
                .estado(p.getEstado())
                .total(p.calcularTotal())
                .detalles(p.getDetalles().stream()
                        .map(d -> DetallePedidoDTO.builder()
                                .medicamentoId(d.getMedicamento().getId())
                                .medicamentoNombre(d.getMedicamento().getNombre())
                                .cantidad(d.getCantidad())
                                .precioUnitario(d.getPrecioUnitario())
                                .subtotal(d.getSubtotal())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}
