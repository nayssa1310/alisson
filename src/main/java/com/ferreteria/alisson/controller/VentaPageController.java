package com.ferreteria.alisson.controller;

import com.ferreteria.alisson.repository.ClienteRepository;
import com.ferreteria.alisson.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VentaPageController {

    @Autowired private ClienteRepository clienteRepo;
    @Autowired private ProductoRepository productoRepo;

    @GetMapping("/ventas/nueva")
    public String paginaVenta(Model model) {
        model.addAttribute("clientes", clienteRepo.findAll());
        model.addAttribute("productos", productoRepo.findAll());
        model.addAttribute("usuarioId", 1);
        return "registrar_venta";
    }
}