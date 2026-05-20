package com.project.sistemaweb.ServiceImpl;

import com.project.sistemaweb.entity.Usuarios;
import com.project.sistemaweb.repository.UsuarioRepository;
import com.project.sistemaweb.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public Usuarios validarLogin(String usuario, String password) {

        Usuarios u = usuarioRepository.findByUsuario(usuario.trim());

        if (u != null && u.getPassword().equals(password.trim())) {
            return u;
        }
        System.out.println("Usuario recibido: [" + usuario + "]");
        System.out.println("Resultado findByUsuario: " + u);
        return null;

    }

    @Override
    public Usuarios buscarPorUsuario(String usuario) {
        return null;
    }

    @Override
    public Usuarios buscarPorId(Long id) {
        return null;
    }

    @Override
    public List<Usuarios> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public void guardar(Usuarios usuario) {
        String codigo = generarCodigoUsuario(usuario.getRol());
        String password = generarPassword(usuario.getNombre(), usuario.getDni());

        usuario.setUsuario(codigo);
        usuario.setPassword(password);
        usuarioRepository.save(usuario);
    }

    @Override
    public void eliminar(Long id) {

    }

    private String generarCodigoUsuario(String rol) {

        Random random = new Random();
        int numero = 101 + random.nextInt(900);

        if (rol.equalsIgnoreCase("1")) {
            return "A90" + numero;
        } else {
            return "V90" + numero;
        }
    }

    public String generarPassword(String nombre, String dni){

        String nombreSimple = nombre.toLowerCase().split(" ")[0];
        String ultimosDni = dni.substring(dni.length() - 4);

        return nombreSimple + ultimosDni;

    }
}
