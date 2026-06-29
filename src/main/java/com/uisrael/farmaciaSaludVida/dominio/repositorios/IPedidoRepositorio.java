package com.uisrael.farmaciaSaludVida.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Pedido;

public interface IPedidoRepositorio {
    Pedido guardar(Pedido pedido);
    Optional<Pedido> buscarPorId(Long id);
    List<Pedido> listar();
}
