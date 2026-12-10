package org.educa.service;

import org.educa.dao.ClienteDAO;
import org.educa.dao.ClienteDAOImpl;
import org.educa.entity.ClienteEntity;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAOImpl();

    /**
     * Método para encontrar un {@link ClienteEntity} por su DNI
     *
     * @param dni DNI del {@link ClienteEntity} a buscar
     * @return {@link ClienteEntity} si está, {@code null} si no está
     */
    public ClienteEntity findByDNI(String dni) {
        return clienteDAO.findByDNI(dni);
    }

    /**
     * Método para guardar un {@link ClienteEntity} en la base de datos
     *
     * @param cliente {@link ClienteEntity} a guardar en la base de datos
     */
    public void saveCliente(ClienteEntity cliente) {
        clienteDAO.saveCliente(cliente);
    }
}
