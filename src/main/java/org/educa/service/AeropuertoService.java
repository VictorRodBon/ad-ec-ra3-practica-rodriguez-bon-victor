package org.educa.service;

import org.educa.dao.AeropuertoDAO;
import org.educa.dao.AeropuertoDAOImpl;
import org.educa.entity.AeropuertoEntity;

import java.util.List;

public class AeropuertoService {
    private final AeropuertoDAO aeropuertoDAO = new AeropuertoDAOImpl();

    /**
     * Método para encontrar todos los {@link AeropuertoEntity}
     *
     * @return lista de {@link AeropuertoEntity}
     */
    public List<AeropuertoEntity> findAll() {
        return aeropuertoDAO.findAll();
    }
}
