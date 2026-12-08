package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ClienteEntity;
import org.educa.entity.ReservaEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public ClienteEntity findByDNI(String dni) {
        try (Session s = HibernateConfiguration.getSessionFactory().openSession()) {
            Query<ClienteEntity> q = s.createQuery(
                    "FROM ClienteEntity c WHERE c.dni = :dni",
                    ClienteEntity.class
            );
            q.setParameter("dni", dni);
            ClienteEntity cliente = q.getSingleResultOrNull();

            if (cliente != null) {
                Hibernate.initialize(cliente.getReservas());
                for (ReservaEntity r : cliente.getReservas()) {
                    Hibernate.initialize(r.getPasajeros());
                }
            }
            return cliente;
        }
    }

    @Override
    public void saveCliente(ClienteEntity cliente) {
        try (Session s = HibernateConfiguration.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(cliente);
            tx.commit();
        }
    }
}
