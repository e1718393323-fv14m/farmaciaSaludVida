package com.uisrael.farmaciaSaludVida.dominio.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vehiculo {
    private Long id;
    private String placa;
    private TipoVehiculo tipo;
    /** Capacidad maxima de pedidos que puede transportar. */
    private int capacidadPedidos;
    private boolean disponible;
}
