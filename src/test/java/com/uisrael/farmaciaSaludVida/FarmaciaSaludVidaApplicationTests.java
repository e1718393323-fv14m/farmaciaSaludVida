package com.uisrael.farmaciaSaludVida;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.farmaciaSaludVida.dominio.entidades.TipoCliente;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.CategoriaEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.ClienteEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.FarmaciaEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.InventarioEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.LaboratorioEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa.MedicamentoEntity;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.ICategoriaJpaRepository;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IClienteJpaRepository;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IFarmaciaJpaRepository;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IInventarioJpaRepository;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.ILaboratorioJpaRepository;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IMedicamentoJpaRepository;

@SpringBootTest
class FarmaciaSaludVidaApplicationTests {

	@Autowired
	private ICategoriaJpaRepository repoCategoria;
	@Autowired
	private ILaboratorioJpaRepository repoLaboratorio;
	@Autowired
	private IMedicamentoJpaRepository repoMedicamento;
	@Autowired
	private IFarmaciaJpaRepository repoFarmacia;
	@Autowired
	private IInventarioJpaRepository repoInventario;
	@Autowired
	private IClienteJpaRepository repoCliente;

	@Test
	void contextLoads() {

		// 1) Categoria (UNIQUE por nombre): insertar solo si no existe
		CategoriaEntity categoria = repoCategoria.findAll().stream()
				.filter(c -> "Analgesicos".equals(c.getNombre()))
				.findFirst()
				.orElseGet(() -> {
					CategoriaEntity nueva = new CategoriaEntity();
					nueva.setNombre("Analgesicos");
					nueva.setDescripcion("Medicamentos para el alivio del dolor");
					return repoCategoria.save(nueva);
				});

		// 2) Laboratorio: insertar solo si no existe (por nombre)
		LaboratorioEntity laboratorio = repoLaboratorio.findAll().stream()
				.filter(l -> "Genfar S.A.".equals(l.getNombre()))
				.findFirst()
				.orElseGet(() -> {
					LaboratorioEntity nuevo = new LaboratorioEntity();
					nuevo.setNombre("Genfar S.A.");
					nuevo.setRuc("1790012345001");
					nuevo.setTelefono("022345678");
					nuevo.setEmail("contacto@genfar.com");
					nuevo.setDireccion("Av. Amazonas y Naciones Unidas, Quito");
					return repoLaboratorio.save(nuevo);
				});

		// 3) Medicamento (UNIQUE por codigo): usar el finder findByCodigo
		MedicamentoEntity medicamento = repoMedicamento.findByCodigo("MED-001")
				.orElseGet(() -> {
					MedicamentoEntity nuevo = new MedicamentoEntity();
					nuevo.setCodigo("MED-001");
					nuevo.setNombre("Paracetamol 500mg");
					nuevo.setDescripcion("Caja x 20 tabletas");
					nuevo.setPrecio(new BigDecimal("2.50"));
					nuevo.setFechaVencimiento(LocalDate.now().plusYears(1));
					nuevo.setRequiereReceta(false);
					nuevo.setCategoria(categoria);
					nuevo.setLaboratorio(laboratorio);
					return repoMedicamento.save(nuevo);
				});

		// 4) Farmacia: insertar solo si no existe (por nombre)
		FarmaciaEntity farmacia = repoFarmacia.findAll().stream()
				.filter(f -> "Farmacia SaludVida - Matriz".equals(f.getNombre()))
				.findFirst()
				.orElseGet(() -> {
					FarmaciaEntity nueva = new FarmaciaEntity();
					nueva.setNombre("Farmacia SaludVida - Matriz");
					nueva.setDireccion("Av. 6 de Diciembre N34-12");
					nueva.setCiudad("Quito");
					nueva.setZona("Norte");
					nueva.setTelefono("023456789");
					return repoFarmacia.save(nueva);
				});

		// 5) Inventario (UNIQUE por farmacia + medicamento): usar el finder
		repoInventario.findByFarmaciaIdAndMedicamentoId(farmacia.getId(), medicamento.getId())
				.orElseGet(() -> {
					InventarioEntity nuevo = new InventarioEntity();
					nuevo.setFarmacia(farmacia);
					nuevo.setMedicamento(medicamento);
					nuevo.setCantidad(100);
					nuevo.setStockMinimo(10);
					return repoInventario.save(nuevo);
				});

		// 6) Cliente (UNIQUE por identificacion): usar el finder findByIdentificacion
		repoCliente.findByIdentificacion("1712345678")
				.orElseGet(() -> {
					ClienteEntity nuevo = new ClienteEntity();
					nuevo.setNombre("Maria Lopez");
					nuevo.setIdentificacion("1712345678");
					nuevo.setTipo(TipoCliente.PARTICULAR);
					nuevo.setEmail("maria.lopez@correo.com");
					nuevo.setTelefono("0991234567");
					nuevo.setDireccion("La Carolina, Quito");
					nuevo.setFrecuenciaCompraMensual(3);
					nuevo.setVolumenCompraMensual(45.0);
					return repoCliente.save(nuevo);
				});

		// 7) Probar una consulta JPQL
		var vencidos = repoMedicamento.buscarVencidos(LocalDate.now());
		System.out.println("Medicamentos vencidos: " + vencidos.size());
		System.out.println("Datos verificados/insertados sin duplicados.");
	}
}