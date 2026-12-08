package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ClienteEntity;
import org.hibernate.Session;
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
            return q.getSingleResultOrNull();
        }
    }

    @Override
    public void saveCliente(ClienteEntity cliente) {
        try (Session s = HibernateConfiguration.getSessionFactory().openSession()){
            s.persist(cliente);
        }
    }
}