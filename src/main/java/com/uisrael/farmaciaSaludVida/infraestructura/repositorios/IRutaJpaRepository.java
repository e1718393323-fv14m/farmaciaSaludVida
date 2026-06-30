package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.RutaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRutaJpaRepository extends JpaRepository<RutaEntity, Long> {
}
