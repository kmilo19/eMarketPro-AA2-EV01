package com.emarketpro.service;

import com.emarketpro.model.Cliente;
import com.emarketpro.repository.ClienteRepository;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Servicio que encapsula la logica de negocio relacionada con clientes.
 */
public class ClienteService {

    private static final Pattern PATRON_CORREO =
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private final ClienteRepository clienteRepository;

    public ClienteService() {
        this.clienteRepository = new ClienteRepository();
    }

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente crearCliente(String nombreCliente, String correo, String telefono) {
        validarNombre(nombreCliente);
        validarCorreo(correo);

        Cliente nuevoCliente = new Cliente(nombreCliente.trim(), correo.trim(), telefono);
        return clienteRepository.insertar(nuevoCliente);
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.obtenerTodos();
    }

    public Optional<Cliente> buscarClientePorId(int idCliente) {
        if (idCliente <= 0) {
            throw new IllegalArgumentException("El id del cliente debe ser mayor a cero.");
        }
        return clienteRepository.buscarPorId(idCliente);
    }

    public boolean actualizarCliente(int idCliente, String nombreCliente,
                                     String correo, String telefono) {
        if (idCliente <= 0) {
            throw new IllegalArgumentException("El id del cliente debe ser mayor a cero.");
        }
        validarNombre(nombreCliente);
        validarCorreo(correo);

        Cliente cliente = new Cliente(idCliente, nombreCliente.trim(),
                                      correo.trim(), telefono, true);
        return clienteRepository.actualizar(cliente);
    }

    public boolean eliminarCliente(int idCliente) {
        if (idCliente <= 0) {
            throw new IllegalArgumentException("El id del cliente debe ser mayor a cero.");
        }
        return clienteRepository.eliminarPorId(idCliente);
    }

    private void validarNombre(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacio.");
        }
    }

    private void validarCorreo(String correo) {
        if (correo == null || !PATRON_CORREO.matcher(correo.trim()).matches()) {
            throw new IllegalArgumentException("Formato de correo invalido: " + correo);
        }
    }
}
