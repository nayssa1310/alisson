package com.ferreteria.alisson.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data 
@Entity 
@Table(name = "detalle_compras")
public class DetalleCompra {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetalle;
    
    @ManyToOne @JoinColumn(name = "id_compra") @JsonIgnore
    private Compra compra;
    
    @ManyToOne @JoinColumn(name = "id_producto")
    private Producto producto;
    
    private Integer cantidad;
    private Double costoUnitario;
    private Double subtotal;
}
