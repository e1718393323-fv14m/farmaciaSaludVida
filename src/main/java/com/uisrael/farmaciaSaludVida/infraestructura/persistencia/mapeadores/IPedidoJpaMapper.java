package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.mapeadores;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;
import com.uisrael.farmaciaSaludVida.dominio.entidades.DetallePedido;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Farmacia;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Pedido;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.ClienteEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.DetallePedidoEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.FarmaciaEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.MedicamentoEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.PedidoEntity;

/**
 * Mapeador JPA <-> Dominio para Pedido (MapStruct, cuerpo a mano).
 * Maneja la lista de detalles y enlaza la referencia inversa (detalle -> pedido).
 */
@Mapper(componentModel = "spring")
public interface IPedidoJpaMapper {

    default Pedido toDomain(PedidoEntity e) {
        if (e == null) {
            return null;
        }
        List<DetallePedido> detalles = e.getDetalles().stream()
                .map(d -> DetallePedido.builder()
                        .id(d.getId())
                        .medicamento(Medicamento.builder()
                                .id(d.getMedicamento().getId())
                                .nombre(d.getMedicamento().getNombre())
                                .build())
                        .cantidad(d.getCantidad())
                        .precioUnitario(d.getPrecioUnitario())
                        .build())
                .collect(Collectors.toList());
        return Pedido.builder()
                .id(e.getId())
                .codigo(e.getCodigo())
                .cliente(Cliente.builder()
                        .id(e.getCliente().getId())
                        .nombre(e.getCliente().getNombre())
                        .build())
                .farmacia(Farmacia.builder()
                        .id(e.getFarmacia().getId())
                        .nombre(e.getFarmacia().getNombre())
                        .build())
                .fecha(e.getFecha())
                .estado(e.getEstado())
                .detalles(detalles)
                .build();
    }

    default PedidoEntity toEntity(Pedido p) {
        if (p == null) {
            return null;
        }
        PedidoEntity entidad = PedidoEntity.builder()
                .id(p.getId())
                .codigo(p.getCodigo())
                .cliente(ClienteEntity.builder().id(p.getCliente().getId()).build())
                .farmacia(FarmaciaEntity.builder().id(p.getFarmacia().getId()).build())
                .fecha(p.getFecha())
                .estado(p.getEstado())
                .build();
        List<DetallePedidoEntity> detalles = p.getDetalles().stream()
                .map(d -> DetallePedidoEntity.builder()
                        .id(d.getId())
                        .medicamento(MedicamentoEntity.builder().id(d.getMedicamento().getId()).build())
                        .cantidad(d.getCantidad())
                        .precioUnitario(d.getPrecioUnitario())
                        .build())
                .collect(Collectors.toList());
        // enlazar la referencia inversa para que JPA guarde la FK pedido_id
        detalles.forEach(d -> d.setPedido(entidad));
        entidad.setDetalles(detalles);
        return entidad;
    }
}
