package com.uisrael.farmaciaSaludVida.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;

public interface IMedicamentoRepositorio {
    Medicamento guardar(Medicamento medicamento);
    Optional<Medicamento> buscarPorId(Long id);
    Optional<Medicamento> buscarPorCodigo(String codigo);
    List<Medicamento> listar();
    boolean existePorCodigo(String codigo);
    void eliminar(Long id);
}
