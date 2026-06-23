package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "empleado")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class EmpleadoEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 150)
    private String nombre;
    @Column(nullable = false, unique = true, length = 20)
    private String identificacion;
    private String cargo;
    private boolean disponible;
}
