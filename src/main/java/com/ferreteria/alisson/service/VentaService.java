package com.ferreteria.alisson.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ferreteria.alisson.model.DetalleVenta;
import com.ferreteria.alisson.model.Producto;
import com.ferreteria.alisson.model.Venta;
import com.ferreteria.alisson.repository.ProductoRepository;
import com.ferreteria.alisson.repository.VentaRepository;

import java.time.LocalDateTime;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;
    @Autowired
    private ProductoRepository productoRepository;

    @Transactional
    public Venta registrarVenta(Venta venta) {
        venta.setFechaHora(LocalDateTime.now());
        venta.setEstado("COMPLETADO");

        double totalCalculado = 0;

        for (DetalleVenta detalle : venta.getDetalles()) {
            Producto prod = productoRepository.findById(detalle.getProducto().getIdProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (prod.getStock() < detalle.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + prod.getNombre());
            }

            prod.setStock(prod.getStock() - detalle.getCantidad());
            productoRepository.save(prod);

            detalle.setVenta(venta);
            detalle.setPrecioUnitario(prod.getPrecio());
            detalle.setSubtotal(prod.getPrecio() * detalle.getCantidad());
            
            totalCalculado += detalle.getSubtotal();
        }

        venta.setMontoTotal(totalCalculado);

        return ventaRepository.save(venta);
    }
}