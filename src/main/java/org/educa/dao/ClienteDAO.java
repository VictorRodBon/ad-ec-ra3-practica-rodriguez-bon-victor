package org.educa.dao;

import org.educa.entity.ClienteEntity;

public interface ClienteDAO {
    /**
     * Método para obtener un {@link ClienteEntity} mediante su DNI
     *
     * @param dni DNI del {@link ClienteEntity} a buscar
     * @return {@link ClienteEntity} si está en la base de datos, {@code null} si no está
     */
    ClienteEntity findByDNI(String dni);

    /**
     * Método para guardar un {@link ClienteEntity} en la base de datos
     *
     * @param cliente {@link ClienteEntity} a guardar en la base de datos
     */
    void saveCliente(ClienteEntity cliente);
}
