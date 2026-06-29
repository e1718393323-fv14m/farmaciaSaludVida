package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Medicamento;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IMedicamentoRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.mapeadores.IMedicamentoJpaMapper;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IMedicamentoJpaRepository;
import org.springframework.stereotype.Component;

/** Adaptador de salida: implementa el puerto del dominio usando Spring Data JPA + MapStruct. */
@Component
public class MedicamentoAdaptador implements IMedicamentoRepositorio {

    private final IMedicamentoJpaRepository repositorio;
    private final IMedicamentoJpaMapper mapper;

    public MedicamentoAdaptador(IMedicamentoJpaRepository repositorio, IMedicamentoJpaMapper mapper) {
        this.repositorio = repositorio;
        this.mapper = mapper;
    }

    @Override
    public Medicamento guardar(Medicamento medicamento) {
        return mapper.toDomain(repositorio.save(mapper.toEntity(medicamento)));
    }

    @Override
    public Optional<Medicamento> buscarPorId(Long id) {
        return repositorio.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Medicamento> buscarPorCodigo(String codigo) {
        return repositorio.findByCodigo(codigo).map(mapper::toDomain);
    }

    @Override
    public List<Medicamento> listar() {
        return repositorio.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public boolean existePorCodigo(String codigo) {
        return repositorio.existsByCodigo(codigo);
    }

    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
