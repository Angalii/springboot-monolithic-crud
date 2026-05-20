package com.project.sistemaweb.repository;

import com.project.sistemaweb.entity.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuarios, Long> {
    Usuarios findByUsuario(String usuario);
}
