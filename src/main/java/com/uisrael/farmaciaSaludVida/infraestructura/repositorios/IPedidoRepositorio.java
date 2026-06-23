package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.util.Optional;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPedidoRepositorio extends JpaRepository<PedidoEntity, Long> {
    Optional<PedidoEntity> findByCodigo(String codigo);
}
