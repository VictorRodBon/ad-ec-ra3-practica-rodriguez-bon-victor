package org.educa.dao;

import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;

import java.util.List;

public interface VueloDAO {
    /**
     * Método para encontrar lista de {@link VueloEntity} mediante un {@link AeropuertoEntity} de origen
     *
     * @param origen {@link AeropuertoEntity} de origen
     * @return Lista de {@link VueloEntity}
     */
    List<VueloEntity> findByOrigen(AeropuertoEntity origen);
}
