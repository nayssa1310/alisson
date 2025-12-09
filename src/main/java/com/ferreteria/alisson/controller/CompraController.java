package com.ferreteria.alisson.controller;

import com.ferreteria.alisson.model.*;
import com.ferreteria.alisson.repository.*;
import com.ferreteria.alisson.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/compras")
public class CompraController {

    @Autowired private ProductoRepository productoRepo;
    @Autowired private ProveedorService proveedorService;
    @Autowired private CompraRepository compraRepo;

    @GetMapping("/nueva")
    public String nuevaCompra(Model model) {
        model.addAttribute("proveedores", proveedorService.obtenerProveedores());
        model.addAttribute("productos", productoRepo.findAll());
        return "registrar_compra";
    }

    @PostMapping("/guardar")
    @ResponseBody
    @Transactional
    public String guardar(@RequestBody Compra compra) {
        compra.setFecha(LocalDateTime.now());
        double total = 0;
        
        for(DetalleCompra det : compra.getDetalles()) {
            Producto p = productoRepo.findById(det.getProducto().getIdProducto()).get();
            p.setStock(p.getStock() + det.getCantidad());
            productoRepo.save(p);
            
            det.setCompra(compra);
            det.setSubtotal(det.getCantidad() * det.getCostoUnitario());
            total += det.getSubtotal();
        }
        compra.setTotal(total);
        compraRepo.save(compra);
        return "ok";
    }
}