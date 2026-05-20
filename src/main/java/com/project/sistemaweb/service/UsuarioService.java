package com.project.sistemaweb.service;

import com.project.sistemaweb.entity.Usuarios;

import java.util.List;

public interface UsuarioService {

    Usuarios validarLogin(String usuario, String password);

    Usuarios buscarPorUsuario(String usuario);

    Usuarios buscarPorId(Long id);

    List<Usuarios> listarUsuarios();

    void guardar(Usuarios usuario);

    void eliminar(Long id);
}
