package com.uisrael.farmaciaSaludVida.aplicacion.excepciones;

/** Regla: los pedidos deben respetar la maquina de estados. */
public class EstadoPedidoInvalidoException extends RuntimeException {
    public EstadoPedidoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
