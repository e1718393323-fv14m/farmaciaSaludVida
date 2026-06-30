package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.farmaciaSaludVida.dominio.entidades.EstadoPedido;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.PedidoEntity;

public interface IPedidoJpaRepository extends JpaRepository<PedidoEntity, Long> {

    // Consulta derivada
    Optional<PedidoEntity> findByCodigo(String codigo);

    @Query("SELECT p FROM PedidoEntity p WHERE p.estado = :estado")
    List<PedidoEntity> buscarPorEstado(@Param("estado") EstadoPedido estado);

    @Query("SELECT p FROM PedidoEntity p WHERE p.cliente.id = :clienteId ORDER BY p.fecha DESC")
    List<PedidoEntity> historialCliente(@Param("clienteId") Long clienteId);

    @Query("SELECT COUNT(p) FROM PedidoEntity p WHERE p.estado = :estado")
    long contarPorEstado(@Param("estado") EstadoPedido estado);
}
