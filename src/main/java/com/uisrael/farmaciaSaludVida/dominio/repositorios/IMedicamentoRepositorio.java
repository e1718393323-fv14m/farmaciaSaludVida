package com.uisrael.farmaciaSaludVida.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;

/**
 * Puerto de salida: define como la aplicacion persiste/consulta medicamentos,
 * sin conocer el detalle de infraestructura (JPA, etc.).
 */
public interface IMedicamentoRepositorio {
    Medicamento guardar(Medicamento medicamento);
    Optional<Medicamento> buscarPorId(Long id);
    Optional<Medicamento> buscarPorCodigo(String codigo);
    List<Medicamento> listar();
    boolean existePorCodigo(String codigo);
    void eliminar(Long id);
}
