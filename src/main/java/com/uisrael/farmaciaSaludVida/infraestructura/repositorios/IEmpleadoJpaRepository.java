package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.EmpleadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEmpleadoJpaRepository extends JpaRepository<EmpleadoEntity, Long> {
}
