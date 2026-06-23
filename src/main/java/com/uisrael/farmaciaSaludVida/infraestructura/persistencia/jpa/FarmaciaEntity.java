package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "farmacia")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class FarmaciaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 150)
    private String nombre;
    private String direccion;
    private String ciudad;
    private String zona;
    private String telefono;
}
