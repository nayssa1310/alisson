package com.ferreteria.alisson.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.ferreteria.alisson.model.Proveedor;

import java.util.List;

@Repository
@Transactional
public class ProveedorDAOImpl implements ProveedorDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Proveedor> listarTodos() {
        return em.createQuery("FROM Proveedor", Proveedor.class).getResultList();
    }

    @Override
    public void guardar(Proveedor proveedor) {
        if(proveedor.getIdProveedor() == null) {
            em.persist(proveedor);
        } else {
            em.merge(proveedor);
        }
    }
}