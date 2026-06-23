package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.VehiculoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVehiculoRepositorio extends JpaRepository<VehiculoEntity, Long> {
}
