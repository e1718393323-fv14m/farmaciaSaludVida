package com.uisrael.farmaciaSaludVida.aplicacion.excepciones;

/** Regla: no se puede vender sin disponibilidad en inventario. */
public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
