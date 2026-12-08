package org.educa.service;

import org.educa.dao.AsientoDAO;
import org.educa.dao.AsientoDAOImpl;
import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;

import java.util.List;

public class AsientoService {
    private final AsientoDAO asientoDAO = new AsientoDAOImpl();
    public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {
        return asientoDAO.findDisponibles(vuelo);
    }
}
