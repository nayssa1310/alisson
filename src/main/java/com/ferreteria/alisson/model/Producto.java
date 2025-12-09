package com.ferreteria.alisson.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto;
    
    private String nombre;
    private String categoria;
    private Integer stock;
    private Double precio;
    
    private String imagen; 
}