package com.emarketpro.service;

import com.emarketpro.model.Cliente;
import com.emarketpro.model.Producto;
import com.emarketpro.model.Venta;
import com.emarketpro.repository.VentaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que encapsula la logica de negocio de ventas.
 * Valida la existencia del cliente y producto antes de registrar.
 */
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ClienteService clienteService;
    private final ProductoService productoService;

    public VentaService() {
        this.ventaRepository = new VentaRepository();
        this.clienteService = new ClienteService();
        this.productoService = new ProductoService();
    }

    public VentaService(VentaRepository ventaRepository,
                        ClienteService clienteService,
                        ProductoService productoService) {
        this.ventaRepository = ventaRepository;
        this.clienteService = clienteService;
        this.productoService = productoService;
    }

    public Venta registrarVenta(int idCliente, int idProducto, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        Cliente cliente = clienteService.buscarClientePorId(idCliente)
            .orElseThrow(() -> new IllegalStateException(
                "Cliente con id " + idCliente + " no existe o esta inactivo."));

        Producto producto = productoService.buscarProductoPorId(idProducto)
            .orElseThrow(() -> new IllegalStateException(
                "Producto con id " + idProducto + " no existe o esta inactivo."));

        if (producto.getCantidadStock() < cantidad) {
            throw new IllegalStateException(
                "Stock insuficiente. Disponible: " + producto.getCantidadStock() +
                ", solicitado: " + cantidad);
        }

        double total = producto.getPrecioUnitario() * cantidad;
        Venta nuevaVenta = new Venta(cliente.getIdCliente(), producto.getIdProducto(), cantidad, total);
        return ventaRepository.insertar(nuevaVenta);
    }

    public List<Venta> listarVentas() {
        return ventaRepository.obtenerTodos();
    }

    public Optional<Venta> buscarVentaPorId(int idVenta) {
        if (idVenta <= 0) {
            throw new IllegalArgumentException("El id de la venta debe ser mayor a cero.");
        }
        return ventaRepository.buscarPorId(idVenta);
    }

    public boolean actualizarVenta(int idVenta, int idCliente, int idProducto,
                                   int cantidad, double total) {
        if (idVenta <= 0) {
            throw new IllegalArgumentException("El id de la venta debe ser mayor a cero.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }
        if (total < 0) {
            throw new IllegalArgumentException("El total no puede ser negativo.");
        }

        Venta venta = new Venta(idCliente, idProducto, cantidad, total);
        venta.setIdVenta(idVenta);
        return ventaRepository.actualizar(venta);
    }

    public boolean eliminarVenta(int idVenta) {
        if (idVenta <= 0) {
            throw new IllegalArgumentException("El id de la venta debe ser mayor a cero.");
        }
        return ventaRepository.eliminarPorId(idVenta);
    }
}
