package com.uisrael.farmaciaSaludVida.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Inventario;

public interface IInventarioRepositorio {
    Inventario guardar(Inventario inventario);
    Optional<Inventario> buscarPorFarmaciaYMedicamento(Long farmaciaId, Long medicamentoId);
    List<Inventario> listarPorFarmacia(Long farmaciaId);
}
