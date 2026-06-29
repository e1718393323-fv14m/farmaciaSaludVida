package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Inventario;
import com.uisrael.farmaciaSaludVida.dominio.repositorios.IInventarioRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.mapeadores.IInventarioJpaMapper;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IInventarioJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class InventarioAdaptador implements IInventarioRepositorio {

    private final IInventarioJpaRepository repositorio;
    private final IInventarioJpaMapper mapper;

    public InventarioAdaptador(IInventarioJpaRepository repositorio, IInventarioJpaMapper mapper) {
        this.repositorio = repositorio;
        this.mapper = mapper;
    }

    @Override
    public Inventario guardar(Inventario inventario) {
        return mapper.toDomain(repositorio.save(mapper.toEntity(inventario)));
    }

    @Override
    public Optional<Inventario> buscarPorFarmaciaYMedicamento(Long farmaciaId, Long medicamentoId) {
        return repositorio.findByFarmaciaIdAndMedicamentoId(farmaciaId, medicamentoId).map(mapper::toDomain);
    }

    @Override
    public List<Inventario> listarPorFarmacia(Long farmaciaId) {
        return repositorio.findByFarmaciaId(farmaciaId).stream().map(mapper::toDomain).collect(Collectors.toList());
    }
}
