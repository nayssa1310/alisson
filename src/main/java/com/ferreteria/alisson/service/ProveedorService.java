package com.ferreteria.alisson.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ferreteria.alisson.dao.ProveedorDAO;
import com.ferreteria.alisson.model.Proveedor;

import java.util.List;

@Service
public class ProveedorService {

    @Autowired
    private ProveedorDAO proveedorDAO;

    public List<Proveedor> obtenerProveedores() {
        return proveedorDAO.listarTodos();
    }

    public void guardar(Proveedor proveedor) {
        proveedorDAO.guardar(proveedor);
    }
}