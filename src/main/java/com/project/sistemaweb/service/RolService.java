package com.project.sistemaweb.service;

import com.project.sistemaweb.entity.Rol;
import org.springframework.stereotype.Service;

import java.util.List;


public interface RolService {
    List<Rol> listarRoles();
    Rol guardar(Rol rol);
    void eliminar(Long id);
}
//SE DEFINE LO QUE EL SISTEMA PUEDE HACER