package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuarioJpaRepository extends JpaRepository<UsuarioEntity, Long> {
}
