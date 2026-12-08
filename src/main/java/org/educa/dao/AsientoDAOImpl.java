package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;
import org.hibernate.Session;

import java.util.List;

public class AsientoDAOImpl implements AsientoDAO {
    @Override
    public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {
        if (vuelo == null || vuelo.getIdVuelo() == null) {
            return List.of();
        }
        try (Session s = HibernateConfiguration.getSessionFactory().openSession()) {
            String hql = """
                    SELECT a
                    FROM AsientoEntity a
                    WHERE a.avion.idAvion = (
                        SELECT v.avion.idAvion FROM VueloEntity v WHERE v.idVuelo = :idVuelo
                    )
                    AND NOT EXISTS (
                        SELECT 1 FROM BilleteEntity b
                        WHERE b.vuelo.idVuelo = :idVuelo AND b.asiento.idAsiento = a.idAsiento
                    )
                    ORDER BY a.codAsiento
                    """;

            return s.createQuery(hql, AsientoEntity.class)
                    .setParameter("idVuelo", vuelo.getIdVuelo())
                    .getResultList();
        }
    }
}
