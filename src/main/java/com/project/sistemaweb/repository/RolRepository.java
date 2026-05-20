package com.project.sistemaweb.repository;

import com.project.sistemaweb.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Rol, Long> {
}
//LOS METODOS POR DEFECTO DE JPA, NO HACE FALTE CREAR OTRO