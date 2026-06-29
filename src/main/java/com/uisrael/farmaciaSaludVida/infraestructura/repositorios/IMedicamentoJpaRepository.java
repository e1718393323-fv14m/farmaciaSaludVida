package com.uisrael.farmaciaSaludVida.infraestructura.repositorios;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.MedicamentoEntity;

@Repository
public interface IMedicamentoJpaRepository extends JpaRepository<MedicamentoEntity, Long> {

    // Consultas derivadas (Spring Data las implementa por el nombre del método)
    Optional<MedicamentoEntity> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);

    // JPQL: navega la relacion medicamento -> categoria usando el punto (m.categoria.nombre)
    @Query("SELECT m FROM MedicamentoEntity m WHERE m.categoria.nombre = :nombreCategoria")
    List<MedicamentoEntity> buscarPorCategoria(@Param("nombreCategoria") String nombreCategoria);

    // JPQL: medicamentos vencidos a una fecha (regla de negocio: no vender vencidos)
    @Query("SELECT m FROM MedicamentoEntity m WHERE m.fechaVencimiento < :fecha")
    List<MedicamentoEntity> buscarVencidos(@Param("fecha") LocalDate fecha);

    // JPQL: buscar por texto en el nombre, insensible a mayusculas (LIKE)
    @Query("SELECT m FROM MedicamentoEntity m WHERE LOWER(m.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<MedicamentoEntity> buscarPorNombre(@Param("texto") String texto);

    // JPQL con funcion de agregacion: cuantos medicamentos tiene un laboratorio
    @Query("SELECT COUNT(m) FROM MedicamentoEntity m WHERE m.laboratorio.id = :laboratorioId")
    long contarPorLaboratorio(@Param("laboratorioId") Long laboratorioId);
}
