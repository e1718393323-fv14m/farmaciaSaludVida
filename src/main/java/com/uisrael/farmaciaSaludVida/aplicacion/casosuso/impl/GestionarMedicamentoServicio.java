package com.uisrael.farmaciaSaludVida.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada.GestionarMedicamentoCasoUso;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IMedicamentoRepositorio;
import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.ReglaNegocioException;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import org.springframework.stereotype.Service;

@Service
public class GestionarMedicamentoServicio implements GestionarMedicamentoCasoUso {

    private final IMedicamentoRepositorio repositorio;

    public GestionarMedicamentoServicio(IMedicamentoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Medicamento registrar(Medicamento medicamento) {
        medicamento.validar(); // categoria + laboratorio + precio
        if (medicamento.getCodigo() != null && repositorio.existePorCodigo(medicamento.getCodigo())) {
            throw new ReglaNegocioException("Ya existe un medicamento con el codigo " + medicamento.getCodigo());
        }
        return repositorio.guardar(medicamento);
    }

    @Override
    public Medicamento actualizar(Long id, Medicamento datos) {
        Medicamento existente = obtener(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setFechaVencimiento(datos.getFechaVencimiento());
        existente.setRequiereReceta(datos.isRequiereReceta());
        existente.setCategoria(datos.getCategoria());
        existente.setLaboratorio(datos.getLaboratorio());
        existente.validar();
        return repositorio.guardar(existente);
    }

    @Override
    public Medicamento obtener(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Medicamento no encontrado: " + id));
    }

    @Override
    public List<Medicamento> listar() {
        return repositorio.listar();
    }

    @Override
    public void eliminar(Long id) {
        obtener(id);
        repositorio.eliminar(id);
    }
}
