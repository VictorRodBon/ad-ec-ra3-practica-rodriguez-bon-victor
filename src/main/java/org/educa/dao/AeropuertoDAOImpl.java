package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.hibernate.Session;

import java.util.List;

public class AeropuertoDAOImpl implements AeropuertoDAO {
    @Override
    public List<AeropuertoEntity> findAll() {
        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
            List<AeropuertoEntity> aeropuertos = session.createQuery(
                            "FROM AeropuertoEntity",
                            AeropuertoEntity.class
                    )
                    .getResultList();

            return aeropuertos;
        }
    }
}
