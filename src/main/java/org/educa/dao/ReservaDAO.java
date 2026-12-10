package org.educa.dao;

import org.educa.entity.ReservaEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public interface ReservaDAO {
    /**
     * Método para verificar si un codReserva se encuentra almacenado en la base de datos
     *
     * @param s          {@link Session} para acceder a la base de datos
     * @param codReserva Código a verificar si se encuentra en la base de datos
     * @return TRUE si existe, FALSE si no existe
     */
    boolean existsByCodReserva(Session s, String codReserva);

    /**
     * Método para almacenar una {@link ReservaEntity} en la base de datos
     *
     * @param s       {@link Session} para acceder a la base de datos
     * @param tx      {@link Transaction}
     * @param reserva {@link ReservaEntity} a almacenar en la base de datos
     */
    void save(Session s, Transaction tx, ReservaEntity reserva);
}
