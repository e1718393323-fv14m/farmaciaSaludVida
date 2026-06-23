package com.uisrael.farmaciaSaludVida.dominio.entidades;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/**
 * Regla de negocio: los pedidos deben pasar por estados definidos antes
 * de ser entregados. Esta maquina de estados controla las transiciones validas.
 */
public enum EstadoPedido {
    PENDIENTE,
    CONFIRMADO,
    EN_PREPARACION,
    EN_RUTA,
    ENTREGADO,
    CANCELADO;

    private static final Map<EstadoPedido, Set<EstadoPedido>> TRANSICIONES = Map.of(
            PENDIENTE,      EnumSet.of(CONFIRMADO, CANCELADO),
            CONFIRMADO,     EnumSet.of(EN_PREPARACION, CANCELADO),
            EN_PREPARACION, EnumSet.of(EN_RUTA, CANCELADO),
            EN_RUTA,        EnumSet.of(ENTREGADO),
            ENTREGADO,      EnumSet.noneOf(EstadoPedido.class),
            CANCELADO,      EnumSet.noneOf(EstadoPedido.class)
    );

    public boolean puedeTransicionarA(EstadoPedido destino) {
        return TRANSICIONES.getOrDefault(this, EnumSet.noneOf(EstadoPedido.class)).contains(destino);
    }

    public boolean esFinal() {
        return this == ENTREGADO || this == CANCELADO;
    }
}
