package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.MedicamentoEntity;

public interface IMedicamentoJpaRepository extends JpaRepository<MedicamentoEntity, Long> {

    Optional<MedicamentoEntity> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);

    @Query("SELECT m FROM MedicamentoEntity m WHERE m.categoria.nombre = :nombreCategoria")
    List<MedicamentoEntity> buscarPorCategoria(@Param("nombreCategoria") String nombreCategoria);

    @Query("SELECT m FROM MedicamentoEntity m WHERE m.fechaVencimiento < :fecha")
    List<MedicamentoEntity> buscarVencidos(@Param("fecha") LocalDate fecha);

    @Query("SELECT m FROM MedicamentoEntity m WHERE LOWER(m.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<MedicamentoEntity> buscarPorNombre(@Param("texto") String texto);

    @Query("SELECT COUNT(m) FROM MedicamentoEntity m WHERE m.laboratorio.id = :laboratorioId")
    long contarPorLaboratorio(@Param("laboratorioId") Long laboratorioId);
}
