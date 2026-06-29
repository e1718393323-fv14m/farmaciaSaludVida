package com.uisrael.farmaciaSaludVida.presentacion.mapeadores;

import java.util.stream.Collectors;

import org.mapstruct.Mapper;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;
import com.uisrael.farmaciaSaludVida.dominio.entidades.DetallePedido;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Farmacia;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Pedido;
import com.uisrael.farmaciaSaludVida.presentacion.dto.request.PedidoRequestDto;
import com.uisrael.farmaciaSaludVida.presentacion.dto.response.DetallePedidoResponseDto;
import com.uisrael.farmaciaSaludVida.presentacion.dto.response.PedidoResponseDto;

/** Mapeador de presentacion: DTO <-> Dominio para Pedido (MapStruct, cuerpo a mano). */
@Mapper(componentModel = "spring")
public interface IPedidoDtoMapper {

    default Pedido toDomain(PedidoRequestDto dto) {
        if (dto == null) {
            return null;
        }
        Pedido pedido = Pedido.builder()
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

    default PedidoResponseDto toResponseDto(Pedido p) {
        if (p == null) {
            return null;
        }
        return PedidoResponseDto.builder()
                .id(p.getId())
                .codigo(p.getCodigo())
                .clienteId(p.getCliente() == null ? null : p.getCliente().getId())
                .clienteNombre(p.getCliente() == null ? null : p.getCliente().getNombre())
                .farmaciaId(p.getFarmacia() == null ? null : p.getFarmacia().getId())
                .fecha(p.getFecha())
                .estado(p.getEstado())
                .total(p.calcularTotal())
                .detalles(p.getDetalles().stream()
                        .map(d -> DetallePedidoResponseDto.builder()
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
