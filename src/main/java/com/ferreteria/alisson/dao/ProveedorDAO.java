package com.ferreteria.alisson.dao;

import java.util.List;

import com.ferreteria.alisson.model.Proveedor;

public interface ProveedorDAO {
    List<Proveedor> listarTodos();
    void guardar(Proveedor proveedor);
}