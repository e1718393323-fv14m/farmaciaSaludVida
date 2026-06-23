package com.uisrael.farmaciaSaludVida.dominio.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Regla de negocio: los clientes se clasifican segun frecuencia y volumen de compra.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {
    private Long id;
    private String nombre;
    private String identificacion;
    private TipoCliente tipo;
    private String email;
    private String telefono;
    private String direccion;
    /** Pedidos realizados en el ultimo mes. */
    private int frecuenciaCompraMensual;
    /** Monto total comprado en el ultimo mes. */
    private double volumenCompraMensual;
    private CategoriaCliente categoria;

    /**
     * Clasifica al cliente combinando frecuencia (numero de pedidos)
     * y volumen (monto) de compra mensual.
     */
    public CategoriaCliente clasificar() {
        if (frecuenciaCompraMensual >= 10 || volumenCompraMensual >= 2000) {
            this.categoria = CategoriaCliente.PREFERENCIAL;
        } else if (frecuenciaCompraMensual >= 5 || volumenCompraMensual >= 800) {
            this.categoria = CategoriaCliente.FRECUENTE;
        } else if (frecuenciaCompraMensual >= 1) {
            this.categoria = CategoriaCliente.REGULAR;
        } else {
            this.categoria = CategoriaCliente.NUEVO;
        }
        return this.categoria;
    }
}
