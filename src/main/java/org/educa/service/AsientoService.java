package org.educa.service;

import org.educa.dao.AsientoDAO;
import org.educa.dao.AsientoDAOImpl;
import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;

import java.math.BigDecimal;
import java.util.List;

public class AsientoService {
    private final AsientoDAO asientoDAO = new AsientoDAOImpl();

    /**
     * Método para encontrar los {@link AsientoEntity} libres de un {@link VueloEntity}
     *
     * @param vuelo {@link VueloEntity} del que se quieren obtener los {@link AsientoEntity} libres
     * @return lista de {@link AsientoEntity} libres con su suplemento calculado
     */
    public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {
        List<AsientoEntity> asientos = asientoDAO.findDisponibles(vuelo);
        calcularPrecio(asientos);
        return asientos;
    }

    /**
     * Método para calcular el precio de una lista de {@link AsientoEntity}
     *
     * @param asientos lista de {@link AsientoEntity}
     */
    private void calcularPrecio(List<AsientoEntity> asientos) {
        if (asientos == null) {
            return;
        }
        for (AsientoEntity a : asientos) {
            if (a == null || a.getClase() == null) {
                continue;
            }
            switch (a.getClase()) {
                case FIRST -> a.setSuplemento(BigDecimal.valueOf(250));
                case BUSINESS -> a.setSuplemento(BigDecimal.valueOf(120));
                case PREMIUM_ECONOMY -> a.setSuplemento(BigDecimal.valueOf(35));
                case TURISTA -> a.setSuplemento(BigDecimal.ZERO);
                default -> throw new IllegalStateException("Clase de asiento no soportada: " + a.getClase());
            }
        }
    }
}
