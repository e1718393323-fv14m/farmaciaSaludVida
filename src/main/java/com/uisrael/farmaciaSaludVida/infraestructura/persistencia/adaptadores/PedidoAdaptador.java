package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Pedido;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IPedidoRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.mapeadores.IPedidoJpaMapper;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IPedidoJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class PedidoAdaptador implements IPedidoRepositorio {

    private final IPedidoJpaRepository repositorio;
    private final IPedidoJpaMapper mapper;

    public PedidoAdaptador(IPedidoJpaRepository repositorio, IPedidoJpaMapper mapper) {
        this.repositorio = repositorio;
        this.mapper = mapper;
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        return mapper.toDomain(repositorio.save(mapper.toEntity(pedido)));
    }

    @Override
    public Optional<Pedido> buscarPorId(Long id) {
        return repositorio.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Pedido> listar() {
        return repositorio.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }
}
