package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "laboratorio")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class LaboratorioEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 150)
    private String nombre;
    @Column(length = 13)
    private String ruc;
    private String telefono;
    private String email;
    private String direccion;
}
