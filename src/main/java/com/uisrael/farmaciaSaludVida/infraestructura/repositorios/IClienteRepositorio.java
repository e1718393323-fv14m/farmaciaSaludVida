package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.util.Optional;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IClienteRepositorio extends JpaRepository<ClienteEntity, Long> {
    Optional<ClienteEntity> findByIdentificacion(String identificacion);
}
