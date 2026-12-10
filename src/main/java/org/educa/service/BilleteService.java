package org.educa.service;

import org.educa.entity.AsientoEntity;
import org.educa.entity.BilleteEntity;
import org.educa.entity.PasajeroEntity;
import org.educa.entity.VueloEntity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;

public class BilleteService {
    private final VueloService vueloService = new VueloService();

    /**
     * Método para calcular el precio de un {@link BilleteEntity}. Aplica descuentos basados en edad y en cantidad de reservas del pasajero.
     *
     * @param billete     {@link BilleteEntity} del que hay que calcular el precio
     * @param numReservas cantidad de reservas del pasajero
     */
    public void calculatePrecio(BilleteEntity billete, int numReservas) {
        BigDecimal precio = vueloService.getPrecioBase(billete.getVuelo());

        AsientoEntity asiento = billete.getAsiento();
        if (asiento != null && asiento.getSuplemento() != null) {
            precio = precio.add(asiento.getSuplemento());
        }

        if (esMenor12(billete)) {
            precio = precio.multiply(new BigDecimal("0.80"));
        }

        if (numReservas > 3) {
            precio = precio.multiply(new BigDecimal("0.90"));
        }

        billete.setPrecio(precio.setScale(2, RoundingMode.HALF_UP));
    }

    /**
     * Método para calcular si un {@link PasajeroEntity} es menor de 12 años
     *
     * @param billete {@link BilleteEntity} del que se quiere saber si el {@link PasajeroEntity} es menor de 12 años
     * @return TRUE si es menor, FALSE si no
     */
    private boolean esMenor12(BilleteEntity billete) {
        PasajeroEntity pasajero = billete.getPasajero();
        VueloEntity vuelo = billete.getVuelo();
        if (pasajero == null || pasajero.getFecNac() == null || vuelo == null || vuelo.getFecSalida() == null) {
            return false;
        }

        LocalDate fechaSalida = vuelo.getFecSalida().toLocalDate();

        return Period.between(pasajero.getFecNac(), fechaSalida).getYears() < 12;
    }
}
