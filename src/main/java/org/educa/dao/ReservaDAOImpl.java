package org.educa.dao;

import org.educa.entity.ReservaEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ReservaDAOImpl implements ReservaDAO {
    @Override
    public boolean existsByCodReserva(Session s, String codReserva) {
        Long total = s.createQuery(
                "SELECT COUNT(r) FROM ReservaEntity r WHERE r.codReserva = :cod", Long.class
        ).setParameter("cod", codReserva).getSingleResult();
        return total > 0;
    }

    @Override
    public void save(Session s, Transaction tx, ReservaEntity reserva) {
        s.persist(reserva);
        tx.commit();
    }
}
