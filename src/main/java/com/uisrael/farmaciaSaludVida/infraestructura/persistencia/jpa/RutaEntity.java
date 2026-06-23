package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ruta")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class RutaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 50)
    private String codigo;
    private LocalDate fecha;
    @Column(name = "zona_destino")
    private String zonaDestino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehiculo_id")
    private VehiculoEntity vehiculo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "repartidor_id")
    private EmpleadoEntity repartidor;

    @OneToMany
    @JoinColumn(name = "ruta_id")
    @Builder.Default
    private List<PedidoEntity> pedidos = new ArrayList<>();
}
