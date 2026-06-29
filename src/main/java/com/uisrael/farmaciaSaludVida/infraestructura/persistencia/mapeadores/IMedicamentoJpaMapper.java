package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Categoria;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Laboratorio;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.CategoriaEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.LaboratorioEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.MedicamentoEntity;

/**
 * Mapeador JPA <-> Dominio para Medicamento.
 * Estilo fifa2026: interfaz anotada con @Mapper de MapStruct (componentModel = spring),
 * pero con el cuerpo del mapeo escrito a mano (metodos default) para controlar las
 * relaciones (categoria, laboratorio) y evitar mapeos ambiguos.
 */
@Mapper(componentModel = "spring")
public interface IMedicamentoJpaMapper {

    default Medicamento toDomain(MedicamentoEntity e) {
        if (e == null) {
            return null;
        }
        return Medicamento.builder()
                .id(e.getId())
                .codigo(e.getCodigo())
                .nombre(e.getNombre())
                .descripcion(e.getDescripcion())
                .precio(e.getPrecio())
                .fechaVencimiento(e.getFechaVencimiento())
                .requiereReceta(e.isRequiereReceta())
                .categoria(e.getCategoria() == null ? null
                        : Categoria.builder()
                            .id(e.getCategoria().getId())
                            .nombre(e.getCategoria().getNombre())
                            .build())
                .laboratorio(e.getLaboratorio() == null ? null
                        : Laboratorio.builder()
                            .id(e.getLaboratorio().getId())
                            .nombre(e.getLaboratorio().getNombre())
                            .build())
                .build();
    }

    default MedicamentoEntity toEntity(Medicamento m) {
        if (m == null) {
            return null;
        }
        return MedicamentoEntity.builder()
                .id(m.getId())
                .codigo(m.getCodigo())
                .nombre(m.getNombre())
                .descripcion(m.getDescripcion())
                .precio(m.getPrecio())
                .fechaVencimiento(m.getFechaVencimiento())
                .requiereReceta(m.isRequiereReceta())
                .categoria(m.getCategoria() == null ? null
                        : CategoriaEntity.builder().id(m.getCategoria().getId()).build())
                .laboratorio(m.getLaboratorio() == null ? null
                        : LaboratorioEntity.builder().id(m.getLaboratorio().getId()).build())
                .build();
    }
}
