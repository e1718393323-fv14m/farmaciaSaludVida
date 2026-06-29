package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.uisrael.farmaciaSaludVida.dominio.entidades.CategoriaCliente;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.ClienteEntity;

@Repository
public interface IClienteJpaRepository extends JpaRepository<ClienteEntity, Long> {

    // Consulta derivada
    Optional<ClienteEntity> findByIdentificacion(String identificacion);

    // JPQL: clientes por categoria (NUEVO, REGULAR, FRECUENTE, PREFERENCIAL)
    @Query("SELECT c FROM ClienteEntity c WHERE c.categoria = :categoria")
    List<ClienteEntity> buscarPorCategoria(@Param("categoria") CategoriaCliente categoria);

    // JPQL: los mejores clientes por volumen de compra mensual
    @Query("SELECT c FROM ClienteEntity c ORDER BY c.volumenCompraMensual DESC")
    List<ClienteEntity> topPorVolumen();
}
