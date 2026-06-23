package com.uisrael.farmaciaSaludVida.infraestructura.persistencia.jpa;

import com.uisrael.farmaciaSaludVida.dominio.entidades.CategoriaCliente;
import com.uisrael.farmaciaSaludVida.dominio.entidades.TipoCliente;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cliente")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ClienteEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 150)
    private String nombre;
    @Column(nullable = false, unique = true, length = 20)
    private String identificacion;
    @Enumerated(EnumType.STRING)
    private TipoCliente tipo;
    private String email;
    private String telefono;
    private String direccion;
    @Column(name = "frecuencia_compra_mensual")
    private int frecuenciaCompraMensual;
    @Column(name = "volumen_compra_mensual")
    private double volumenCompraMensual;
    @Enumerated(EnumType.STRING)
    private CategoriaCliente categoria;
}
