package com.ferreteria.alisson.controller;

import com.ferreteria.alisson.model.Cliente;
import com.ferreteria.alisson.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaClientes", repository.findAll());
        return "lista_clientes";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "formulario_cliente";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cliente cliente) {
        repository.save(cliente);
        return "redirect:/clientes";
    }
}