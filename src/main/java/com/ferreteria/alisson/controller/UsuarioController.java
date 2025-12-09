package com.ferreteria.alisson.controller;

import com.ferreteria.alisson.model.Usuario;
import com.ferreteria.alisson.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaUsuarios", repository.findAll());
        return "lista_usuarios";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "formulario_usuario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario) {
        if(usuario.getEstado() == null) usuario.setEstado("ACTIVO");
        repository.save(usuario);
        return "redirect:/usuarios";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        repository.deleteById(id);
        return "redirect:/usuarios";
    }
}