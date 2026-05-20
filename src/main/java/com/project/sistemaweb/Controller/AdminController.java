package com.project.sistemaweb.Controller;

import com.project.sistemaweb.entity.Rol;
import com.project.sistemaweb.entity.Usuarios;
import com.project.sistemaweb.service.RolService;
import com.project.sistemaweb.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolService rolService;

    @PostMapping("/usuarios/guardar")
    public String guardarUsuario(Usuarios usuario){

        usuarioService.guardar(usuario);

        return "redirect:/pages/adminUsuario.html";
    }

    @GetMapping("/usuarios")
    @ResponseBody
    public List<Usuarios> listarUsuarios(){
        return usuarioService.listarUsuarios();
    }

    // ROLES
    @GetMapping("/roles")
    @ResponseBody
    public List<Rol> listarRoles(){
        return rolService.listarRoles();
    }

    // GUARDAR ROL
    @PostMapping("/roles/guardar")
    public String guardarRol(Rol rol){
        rolService.guardar(rol);
        return "redirect:/pages/adminRol.html";
    }
}
