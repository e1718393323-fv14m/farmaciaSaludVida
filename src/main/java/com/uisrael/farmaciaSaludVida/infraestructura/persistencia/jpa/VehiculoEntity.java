package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import com.uisrael.farmaciaSaludVida.dominio.entidades.TipoVehiculo;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vehiculo")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class VehiculoEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 10)
    private String placa;
    @Enumerated(EnumType.STRING)
    private TipoVehiculo tipo;
    @Column(name = "capacidad_pedidos")
    private int capacidadPedidos;
    private boolean disponible;
}
