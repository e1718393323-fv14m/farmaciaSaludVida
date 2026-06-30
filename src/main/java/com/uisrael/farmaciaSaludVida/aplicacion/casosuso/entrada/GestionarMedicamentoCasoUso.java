package com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;

public interface GestionarMedicamentoCasoUso {
    Medicamento registrar(Medicamento medicamento);
    Medicamento actualizar(Long id, Medicamento medicamento);
    Medicamento obtener(Long id);
    List<Medicamento> listar();
    void eliminar(Long id);
}
