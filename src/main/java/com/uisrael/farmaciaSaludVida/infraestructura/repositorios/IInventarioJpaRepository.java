package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.InventarioEntity;

@Repository
public interface IInventarioJpaRepository extends JpaRepository<InventarioEntity, Long> {

    // Consultas derivadas
    Optional<InventarioEntity> findByFarmaciaIdAndMedicamentoId(Long farmaciaId, Long medicamentoId);
    List<InventarioEntity> findByFarmaciaId(Long farmaciaId);

    // JPQL: productos bajo el stock minimo (compara dos atributos de la misma entidad)
    @Query("SELECT i FROM InventarioEntity i WHERE i.cantidad <= i.stockMinimo")
    List<InventarioEntity> buscarBajoStockMinimo();

    // JPQL: lo que si esta disponible en una farmacia
    @Query("SELECT i FROM InventarioEntity i WHERE i.farmacia.id = :farmaciaId AND i.cantidad > 0")
    List<InventarioEntity> disponibleEnFarmacia(@Param("farmaciaId") Long farmaciaId);
}
