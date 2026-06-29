package com.uisrael.farmaciaSaludVida.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada.GestionarInventarioCasoUso;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IInventarioRepositorio;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IMedicamentoRepositorio;
import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Farmacia;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Inventario;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import org.springframework.stereotype.Service;

@Service
public class GestionarInventarioServicio implements GestionarInventarioCasoUso {

    private final IInventarioRepositorio inventarioRepositorio;
    private final IMedicamentoRepositorio medicamentoRepositorio;

    public GestionarInventarioServicio(IInventarioRepositorio inventarioRepositorio,
                                       IMedicamentoRepositorio medicamentoRepositorio) {
        this.inventarioRepositorio = inventarioRepositorio;
        this.medicamentoRepositorio = medicamentoRepositorio;
    }

    @Override
    public Inventario registrarStock(Long farmaciaId, Long medicamentoId, int cantidad, int stockMinimo) {
        Medicamento medicamento = medicamentoRepositorio.buscarPorId(medicamentoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Medicamento no encontrado: " + medicamentoId));

        Inventario inventario = inventarioRepositorio
                .buscarPorFarmaciaYMedicamento(farmaciaId, medicamentoId)
                .orElse(Inventario.builder()
                        .farmacia(Farmacia.builder().id(farmaciaId).build())
                        .medicamento(medicamento)
                        .cantidad(0)
                        .stockMinimo(stockMinimo)
                        .build());

        inventario.reponer(cantidad);
        inventario.setStockMinimo(stockMinimo);
        return inventarioRepositorio.guardar(inventario);
    }

    @Override
    public Inventario reponer(Long farmaciaId, Long medicamentoId, int unidades) {
        Inventario inventario = inventarioRepositorio
                .buscarPorFarmaciaYMedicamento(farmaciaId, medicamentoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe inventario para esa farmacia/medicamento."));
        inventario.reponer(unidades);
        return inventarioRepositorio.guardar(inventario);
    }

    @Override
    public List<Inventario> listarPorFarmacia(Long farmaciaId) {
        return inventarioRepositorio.listarPorFarmacia(farmaciaId);
    }
}
