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
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.ICategoriaRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IClienteRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IFarmaciaRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IInventarioRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.ILaboratorioRepositorio;
import com.uisrael.farmaciaSaludVida.infraestructura.repositorios.IMedicamentoRepositorio;

@SpringBootTest
class FarmaciaSaludVidaApplicationTests {

	@Autowired
	private ICategoriaRepositorio repoCategoria;
	@Autowired
	private ILaboratorioRepositorio repoLaboratorio;
	@Autowired
	private IMedicamentoRepositorio repoMedicamento;
	@Autowired
	private IFarmaciaRepositorio repoFarmacia;
	@Autowired
	private IInventarioRepositorio repoInventario;
	@Autowired
	private IClienteRepositorio repoCliente;

	@Test
	void contextLoads() {

		// 1) Categoria
		CategoriaEntity categoria = new CategoriaEntity();
		categoria.setNombre("Analgesicos");
		categoria.setDescripcion("Medicamentos para el alivio del dolor");
		repoCategoria.save(categoria);

		// 2) Laboratorio
		LaboratorioEntity laboratorio = new LaboratorioEntity();
		laboratorio.setNombre("Rivefar S.A.");
		laboratorio.setRuc("1790012345001");
		laboratorio.setTelefono("022345678");
		laboratorio.setEmail("contacto@rivefar.com.ec");
		laboratorio.setDireccion("Av. Amazonas y Naciones Unidas, Quito");
		repoLaboratorio.save(laboratorio);

		// 3) Medicamento (requiere categoria + laboratorio)
		MedicamentoEntity medicamento = new MedicamentoEntity();
		medicamento.setCodigo("MED-001");
		medicamento.setNombre("Paracetamol 500mg");
		medicamento.setDescripcion("Caja x 20 tabletas");
		medicamento.setPrecio(new BigDecimal("2.50"));
		medicamento.setFechaVencimiento(LocalDate.now().plusYears(1));
		medicamento.setRequiereReceta(false);
		medicamento.setCategoria(categoria);
		medicamento.setLaboratorio(laboratorio);
		repoMedicamento.save(medicamento);

		// 4) Farmacia
		FarmaciaEntity farmacia = new FarmaciaEntity();
		farmacia.setNombre("Farmacia SaludVida - Matriz");
		farmacia.setDireccion("Av. 6 de Diciembre N34-12");
		farmacia.setCiudad("Quito");
		farmacia.setZona("Norte");
		farmacia.setTelefono("023456789");
		repoFarmacia.save(farmacia);

		// 5) Inventario (stock del medicamento)
		InventarioEntity inventario = new InventarioEntity();
		inventario.setFarmacia(farmacia);
		inventario.setMedicamento(medicamento);
		inventario.setCantidad(100);
		inventario.setStockMinimo(10);
		repoInventario.save(inventario);

		// 6) Cliente
		ClienteEntity cliente = new ClienteEntity();
		cliente.setNombre("Maria Lopez");
		cliente.setIdentificacion("1712345678");
		cliente.setTipo(TipoCliente.PARTICULAR);
		cliente.setEmail("maria.lopez@gmail.com");
		cliente.setTelefono("0991234567");
		cliente.setDireccion("La Carolina, Quito");
		cliente.setFrecuenciaCompraMensual(3);
		cliente.setVolumenCompraMensual(45.0);
		repoCliente.save(cliente);
	}
}