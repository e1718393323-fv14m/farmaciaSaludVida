package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categoria")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CategoriaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 100)
    private String nombre;
    @Column(length = 255)
    private String descripcion;
}
