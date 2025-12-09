package com.ferreteria.alisson.controller;

import com.ferreteria.alisson.model.Producto;
import com.ferreteria.alisson.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository repository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaProductos", repository.findAll());
        return "lista_productos";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "formulario_producto";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Integer id, Model model) {
        Producto prod = repository.findById(id).orElse(null);
        model.addAttribute("producto", prod);
        return "formulario_producto";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto, @RequestParam("file") MultipartFile imagen) {
        if (!imagen.isEmpty()) {
            try {
                Path directorioImagenes = Paths.get("uploads");
                if (!Files.exists(directorioImagenes)) {
                    Files.createDirectories(directorioImagenes);
                }

                String nombreImagen = UUID.randomUUID().toString() + "_" + imagen.getOriginalFilename();
                Path rutaCompleta = directorioImagenes.resolve(nombreImagen);
                
                Files.write(rutaCompleta, imagen.getBytes());
                producto.setImagen(nombreImagen);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            if (producto.getIdProducto() != null) {
                Producto p = repository.findById(producto.getIdProducto()).orElse(null);
                if (p != null) producto.setImagen(p.getImagen());
            }
        }
        
        repository.save(producto);
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        repository.deleteById(id);
        return "redirect:/productos";
    }
}