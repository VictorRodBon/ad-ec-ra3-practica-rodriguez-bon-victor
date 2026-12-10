package org.educa.dao;

import org.educa.entity.AeropuertoEntity;

import java.util.List;

public interface AeropuertoDAO {
    /**
     * Método para encontrar todos los {@link AeropuertoEntity}
     *
     * @return lista de {@link AeropuertoEntity}
     */
    List<AeropuertoEntity> findAll();
}
