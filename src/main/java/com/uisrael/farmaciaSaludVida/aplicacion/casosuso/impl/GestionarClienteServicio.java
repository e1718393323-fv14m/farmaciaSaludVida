package com.uisrael.farmaciaSaludVida.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada.GestionarClienteCasoUso;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IClienteRepositorio;
import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;
import org.springframework.stereotype.Service;

@Service
public class GestionarClienteServicio implements GestionarClienteCasoUso {

    private final IClienteRepositorio repositorio;

    public GestionarClienteServicio(IClienteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Cliente registrar(Cliente cliente) {
        cliente.clasificar(); // regla: clasificar por frecuencia y volumen
        return repositorio.guardar(cliente);
    }

    @Override
    public Cliente obtener(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado: " + id));
    }

    @Override
    public List<Cliente> listar() {
        return repositorio.listar();
    }
}
