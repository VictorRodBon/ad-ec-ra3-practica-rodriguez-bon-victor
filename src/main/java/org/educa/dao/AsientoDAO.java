package org.educa.dao;

import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;

import java.util.List;

public interface AsientoDAO {
    /**
     * Método para obtener los {@link AsientoEntity} de un {@link VueloEntity} pasado por parámetro
     *
     * @param vuelo {@link VueloEntity} del que se quieren obtener los {@link AsientoEntity}
     * @return lista de {@link AsientoEntity}
     */
    List<AsientoEntity> findDisponibles(VueloEntity vuelo);
}
