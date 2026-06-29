package com.uisrael.farmaciaSaludVida.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Cliente;

public interface GestionarClienteCasoUso {
    /** Registra y clasifica al cliente segun frecuencia y volumen de compra. */
    Cliente registrar(Cliente cliente);
    Cliente obtener(Long id);
    List<Cliente> listar();
}
