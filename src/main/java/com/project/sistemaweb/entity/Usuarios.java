package com.project.sistemaweb.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "usuarios")

public class Usuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;
    private String apellido2;

    @Column(unique = true)
    private String dni;

    private String telefono;

    private String rol;

    @Column(unique = true)
    private String usuario;

    private String password;
}
