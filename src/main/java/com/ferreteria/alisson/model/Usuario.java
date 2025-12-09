package com.ferreteria.alisson.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuario;
    
    private String nombres;
    private String apellidos;
    private String username;
    private String password;
    private String rol; 
    private String estado;
}