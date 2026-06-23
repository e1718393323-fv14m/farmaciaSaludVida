package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.util.Optional;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.MedicamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMedicamentoRepositorio extends JpaRepository<MedicamentoEntity, Long> {
    Optional<MedicamentoEntity> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
}
