package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.InventarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IInventarioRepositorio extends JpaRepository<InventarioEntity, Long> {
    Optional<InventarioEntity> findByFarmaciaIdAndMedicamentoId(Long farmaciaId, Long medicamentoId);
    List<InventarioEntity> findByFarmaciaId(Long farmaciaId);
}
