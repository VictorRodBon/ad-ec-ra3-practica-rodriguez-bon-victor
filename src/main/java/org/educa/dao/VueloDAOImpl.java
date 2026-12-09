package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.EstadoVuelo;
import org.educa.entity.VueloEntity;
import org.hibernate.Session;

import java.util.List;

public class VueloDAOImpl implements VueloDAO {

    @Override
    public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {
        if (origen == null || origen.getIdAeropuerto() == null) {
            return List.of();
        }
        try (Session s = HibernateConfiguration.getSessionFactory().openSession()) {
            String hql = """
                    SELECT DISTINCT v
                    FROM VueloEntity v
                    JOIN FETCH v.destino
                    LEFT JOIN FETCH v.tripulacion
                    WHERE v.origen.idAeropuerto = :idOrigen
                      AND v.estado <> :estado
                    ORDER BY v.fecSalida
                    """;

            return s.createQuery(hql, VueloEntity.class)
                    .setParameter("idOrigen", origen.getIdAeropuerto())
                    .setParameter("estado", EstadoVuelo.CANCELADO)
                    .getResultList();
        }
    }
}