package com.uisrael.farmaciaSaludVida.presentacion.controladores;

import java.time.LocalDateTime;
import java.util.Map;

import com.uisrael.farmaciaSaludVida.aplicacion.excepciones.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    private Map<String, Object> cuerpo(HttpStatus estado, String mensaje) {
        return Map.of(
                "timestamp", LocalDateTime.now().toString(),
                "estado", estado.value(),
                "error", estado.getReasonPhrase(),
                "mensaje", mensaje);
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Object> noEncontrado(RecursoNoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(cuerpo(HttpStatus.NOT_FOUND, ex.getMessage()));
    }

    @ExceptionHandler({MedicamentoVencidoException.class, StockInsuficienteException.class,
            EstadoPedidoInvalidoException.class, ReglaNegocioException.class})
    public ResponseEntity<Object> reglaNegocio(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(cuerpo(HttpStatus.CONFLICT, ex.getMessage()));
    }

    @ExceptionHandler({IllegalStateException.class, IllegalArgumentException.class})
    public ResponseEntity<Object> dominio(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(cuerpo(HttpStatus.BAD_REQUEST, ex.getMessage()));
    }
}
