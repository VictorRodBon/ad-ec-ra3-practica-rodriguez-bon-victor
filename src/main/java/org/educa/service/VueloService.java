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

    /**
     * Método para encontrar {@link VueloEntity} que tienen como origen un {@link AeropuertoEntity} pasado por parámetro
     *
     * @param origen {@link AeropuertoEntity} del que se quieren obtener los {@link VueloEntity} con origen en él
     * @return Lista de {@link VueloEntity}
     */
    public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {
        return vueloDAO.findByOrigen(origen);
    }

    /**
     * Método para calcular el precio base de un {@link VueloEntity}
     *
     * @param vuelo {@link VueloEntity} del que se quiere calcular el precio base.
     * @return {@link BigDecimal} con el precio del billete redondeado a centésimas por encima
     */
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
