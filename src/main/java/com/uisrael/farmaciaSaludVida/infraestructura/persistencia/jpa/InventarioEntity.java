package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "inventario",
       uniqueConstraints = @UniqueConstraint(columnNames = {"farmacia_id", "medicamento_id"}))
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class InventarioEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "farmacia_id", nullable = false)
    private FarmaciaEntity farmacia;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "medicamento_id", nullable = false)
    private MedicamentoEntity medicamento;

    @Column(nullable = false)
    private int cantidad;
    @Column(name = "stock_minimo")
    private int stockMinimo;
}
