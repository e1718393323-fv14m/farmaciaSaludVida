package com.uisrael.farmaciaSaludVida.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;

public interface IClienteRepositorio {
    Cliente guardar(Cliente cliente);
    Optional<Cliente> buscarPorId(Long id);
    Optional<Cliente> buscarPorIdentificacion(String identificacion);
    List<Cliente> listar();
}
