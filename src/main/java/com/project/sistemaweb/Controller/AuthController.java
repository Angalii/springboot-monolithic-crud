package com.project.sistemaweb.Controller;

import com.project.sistemaweb.entity.Usuarios;
import com.project.sistemaweb.repository.UsuarioRepository;
import com.project.sistemaweb.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class AuthController {
    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public String login(@RequestParam String usuario,
                        @RequestParam String password,
                        HttpSession session){

        System.out.println("Usuario: " + usuario);
        System.out.println("Password: " + password);
        Usuarios u = usuarioService.validarLogin(usuario, password);

        if(u != null){
            // GUARDAR USUARIO EN SESIÓN
            session.setAttribute("usuarioLogueado", u);

            if(u.getRol().equals("Administrador")){
                return "redirect:/pages/admin.html";
            }

            if(u.getRol().equals("VENDEDOR")){
                return "redirect:/vendedor.html";
            }

        }
        return "redirect:/login.html?error=true";
    }

    @GetMapping("/listar")
    public List<Usuarios> listarUsuarios(){
        return usuarioService.listarUsuarios();
    }
    @GetMapping("/usuarios-test")
    public List<Usuarios> listar(){
        return usuarioRepository.findAll();
    }

    @GetMapping("/usuario-logueado")
    @ResponseBody
    public Usuarios usuarioLogueado(HttpSession session){

        return (Usuarios) session.getAttribute("usuarioLogueado");

    }
}
