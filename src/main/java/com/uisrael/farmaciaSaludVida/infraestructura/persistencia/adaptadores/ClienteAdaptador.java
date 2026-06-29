package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IClienteRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IClienteJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class ClienteAdaptador implements IClienteRepositorio {

    private final IClienteJpaRepository repositorio;
    private final IClienteJpaMapper mapper;

    public ClienteAdaptador(IClienteJpaRepository repositorio, IClienteJpaMapper mapper) {
        this.repositorio = repositorio;
        this.mapper = mapper;
    }

    @Override
    public Cliente guardar(Cliente c) {
        return mapper.toDomain(repositorio.save(mapper.toEntity(c)));
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return repositorio.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Cliente> buscarPorIdentificacion(String identificacion) {
        return repositorio.findByIdentificacion(identificacion).map(mapper::toDomain);
    }

    @Override
    public List<Cliente> listar() {
        return repositorio.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }
}
