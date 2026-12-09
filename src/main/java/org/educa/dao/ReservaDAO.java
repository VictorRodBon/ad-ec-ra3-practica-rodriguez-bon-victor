package org.educa.dao;

import org.educa.entity.ReservaEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public interface ReservaDAO {
    boolean existsByCodReserva(Session s, String codReserva);

    void save(Session s, Transaction tx, ReservaEntity reserva);
}
