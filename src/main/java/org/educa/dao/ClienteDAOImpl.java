package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ClienteEntity;
import org.hibernate.Session;
import org.hibernate.query.MutationQuery;

public class ClienteDAOImpl implements ClienteDAO {
    @Override
    public ClienteEntity findByDNI(String dni) {
        try (Session s = HibernateConfiguration.getSessionFactory().openSession()){
            MutationQuery q = s.createMutationQuery("FROM ClienteEntity c WHERE c.dni = :dni");
        }
        return null;
    }
}
