package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.LaboratorioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ILaboratorioJpaRepository extends JpaRepository<LaboratorioEntity, Long> {
}
