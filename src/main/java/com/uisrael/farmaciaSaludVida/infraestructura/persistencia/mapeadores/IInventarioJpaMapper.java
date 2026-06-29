package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Farmacia;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Inventario;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.FarmaciaEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.InventarioEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.MedicamentoEntity;

/** Mapeador JPA <-> Dominio para Inventario (MapStruct, cuerpo a mano). */
@Mapper(componentModel = "spring")
public interface IInventarioJpaMapper {

    default Inventario toDomain(InventarioEntity e) {
        if (e == null) {
            return null;
        }
        return Inventario.builder()
                .id(e.getId())
                .farmacia(Farmacia.builder()
                        .id(e.getFarmacia().getId())
                        .nombre(e.getFarmacia().getNombre())
                        .build())
                .medicamento(Medicamento.builder()
                        .id(e.getMedicamento().getId())
                        .nombre(e.getMedicamento().getNombre())
                        .precio(e.getMedicamento().getPrecio())
                        .fechaVencimiento(e.getMedicamento().getFechaVencimiento())
                        .build())
                .cantidad(e.getCantidad())
                .stockMinimo(e.getStockMinimo())
                .build();
    }

    default InventarioEntity toEntity(Inventario i) {
        if (i == null) {
            return null;
        }
        return InventarioEntity.builder()
                .id(i.getId())
                .farmacia(FarmaciaEntity.builder().id(i.getFarmacia().getId()).build())
                .medicamento(MedicamentoEntity.builder().id(i.getMedicamento().getId()).build())
                .cantidad(i.getCantidad())
                .stockMinimo(i.getStockMinimo())
                .build();
    }
}
