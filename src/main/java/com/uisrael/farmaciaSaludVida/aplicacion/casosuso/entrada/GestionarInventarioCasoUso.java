package com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Inventario;

public interface GestionarInventarioCasoUso {
    Inventario registrarStock(Long farmaciaId, Long medicamentoId, int cantidad, int stockMinimo);
    Inventario reponer(Long farmaciaId, Long medicamentoId, int unidades);
    List<Inventario> listarPorFarmacia(Long farmaciaId);
}
