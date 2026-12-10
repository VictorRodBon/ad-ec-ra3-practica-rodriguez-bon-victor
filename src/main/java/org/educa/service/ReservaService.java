package org.educa.service;

import org.educa.configuration.HibernateConfiguration;
import org.educa.dao.ReservaDAO;
import org.educa.dao.ReservaDAOImpl;
import org.educa.entity.BilleteEntity;
import org.educa.entity.EstadoReserva;
import org.educa.entity.PasajeroEntity;
import org.educa.entity.ReservaEntity;
import org.educa.util.ReservaUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDateTime;

public class ReservaService {
    private final ReservaDAO reservaDAO = new ReservaDAOImpl();

    /**
     * Método para almacenar una {@link ReservaEntity} en la base de datos
     *
     * @param reserva {@link ReservaEntity} a guardar
     */
    public void save(ReservaEntity reserva) {
        try (Session s = HibernateConfiguration.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                reserva.setEstado(EstadoReserva.CONFIRMADA);
                reserva.setFecReserva(LocalDateTime.now());
                reserva.setCodReserva(generarCodigoUnico(s));

                for (PasajeroEntity p : reserva.getPasajeros()) {
                    p.setReserva(reserva);
                    for (BilleteEntity b : p.getBilletes()) {
                        b.setPasajero(p);
                    }
                }

                reservaDAO.save(s, tx, reserva);
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }

        }

    }

    private String generarCodigoUnico(Session s) {
        String codigo;
        do {
            codigo = ReservaUtils.generarCodigoReserva();
        } while (reservaDAO.existsByCodReserva(s, codigo));
        return codigo;
    }
}
