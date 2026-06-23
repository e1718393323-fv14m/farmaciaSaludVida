package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.uisrael.farmaciaSaludVida.dominio.entidades.EstadoPedido;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pedido")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class PedidoEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteEntity cliente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "farmacia_id", nullable = false)
    private FarmaciaEntity farmacia;

    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoPedido estado;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<DetallePedidoEntity> detalles = new ArrayList<>();
}
