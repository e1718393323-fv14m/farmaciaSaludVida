package com.uisrael.farmaciaSaludVida.aplicacion.excepciones;

/** Regla: no se puede vender un medicamento vencido. */
public class MedicamentoVencidoException extends RuntimeException {
    public MedicamentoVencidoException(String mensaje) {
        super(mensaje);
    }
}
