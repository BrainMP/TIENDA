package com.electroshop.controller;

import com.electroshop.model.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HogarController {

    private final Usuario usuarioModel;

    public HogarController(Usuario usuarioModel) {
        this.usuarioModel = usuarioModel;
    }

    @GetMapping("/")
    public String inicio() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String correo,
            @RequestParam String contrasena,
            Model model
    ) {
        Usuario usuario = usuarioModel.validarLogin(correo, contrasena);

        if (usuario != null) {
            model.addAttribute("usuario", usuario);
            model.addAttribute("usuarios", usuarioModel.listarUsuarios());
            return "usuarios";
        }

        model.addAttribute("error", "Correo o contraseña incorrectos");
        return "login";
    }

    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(Usuario usuario, Model model) {
        usuarioModel.registrarUsuario(usuario);

        model.addAttribute("mensaje", "Usuario registrado correctamente. Ahora puedes iniciar sesión.");
        return "login";
    }

    @GetMapping("/usuarios/eliminar/{id}")
    public String eliminarUsuario(@PathVariable int id) {
        usuarioModel.eliminarUsuario(id);
        return "redirect:/";
    }

    @GetMapping("/usuarios/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
        Usuario usuarioEditar = usuarioModel.buscarPorId(id);

        if (usuarioEditar == null) {
            return "redirect:/";
        }

        model.addAttribute("usuario", usuarioEditar);
        return "editar-usuario";
    }

    @PostMapping("/usuarios/actualizar")
    public String actualizarUsuario(Usuario usuario) {
        usuarioModel.actualizarUsuario(usuario);
        return "redirect:/";
    }
}
