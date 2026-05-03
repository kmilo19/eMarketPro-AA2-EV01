package com.emarketpro.controller;

import com.emarketpro.model.Cliente;
import com.emarketpro.service.ClienteService;

import java.util.List;
import java.util.Optional;

/**
 * Controlador para la entidad Cliente.
 */
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController() {
        this.clienteService = new ClienteService();
    }

    public Cliente registrarCliente(String nombreCliente, String correo, String telefono) {
        return clienteService.crearCliente(nombreCliente, correo, telefono);
    }

    public List<Cliente> consultarClientes() {
        return clienteService.listarClientes();
    }

    public Optional<Cliente> consultarClientePorId(int idCliente) {
        return clienteService.buscarClientePorId(idCliente);
    }

    public boolean modificarCliente(int idCliente, String nombreCliente,
                                    String correo, String telefono) {
        return clienteService.actualizarCliente(idCliente, nombreCliente, correo, telefono);
    }

    public boolean darDeBajaCliente(int idCliente) {
        return clienteService.eliminarCliente(idCliente);
    }
}
