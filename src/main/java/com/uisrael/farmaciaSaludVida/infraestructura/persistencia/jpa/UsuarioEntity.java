package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import com.uisrael.farmaciaSaludVida.dominio.entidades.Rol;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuario")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class UsuarioEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 50)
    private String username;
    @Column(nullable = false)
    private String password;
    private String email;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Rol rol;
    private boolean activo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farmacia_id")
    private FarmaciaEntity farmacia;
}
