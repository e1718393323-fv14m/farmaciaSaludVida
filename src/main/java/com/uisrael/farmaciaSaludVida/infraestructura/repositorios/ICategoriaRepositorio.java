package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ICategoriaRepositorio extends JpaRepository<CategoriaEntity, Long> {
}
