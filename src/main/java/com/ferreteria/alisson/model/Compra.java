package com.ferreteria.alisson.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity 
@Table(name = "compras")
public class Compra {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCompra;
    
    @ManyToOne 
    @JoinColumn(name = "id_proveedor")
    private Proveedor proveedor;
    
    private LocalDateTime fecha;
    private Double total;
    
    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL)
    private List<DetalleCompra> detalles;
}