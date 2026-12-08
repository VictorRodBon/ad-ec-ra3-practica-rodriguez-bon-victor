package org.educa.service;

import org.educa.dao.VueloDAO;
import org.educa.dao.VueloDAOImpl;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class VueloService {
    private final VueloDAO vueloDAO = new VueloDAOImpl();

    public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {
        return vueloDAO.findByOrigen(origen);
    }

    public BigDecimal getPrecioBase(VueloEntity vuelo) {
        if (vuelo == null || vuelo.getFecSalida() == null || vuelo.getFecLlegada() == null) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        LocalDateTime inicio = vuelo.getFecSalida();
        LocalDateTime fin = vuelo.getFecLlegada();

        if (!fin.isAfter(inicio)) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        long minutos = Duration.between(inicio, fin).toMinutes();
        BigDecimal tarifaPorMinuto = new BigDecimal("0.75");

        return tarifaPorMinuto
                .multiply(BigDecimal.valueOf(minutos))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
