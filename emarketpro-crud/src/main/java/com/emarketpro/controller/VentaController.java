package com.emarketpro.controller;

import com.emarketpro.model.Venta;
import com.emarketpro.service.VentaService;

import java.util.List;
import java.util.Optional;

/**
 * Controlador para la entidad Venta.
 */
public class VentaController {

    private final VentaService ventaService;

    public VentaController() {
        this.ventaService = new VentaService();
    }

    public Venta registrarVenta(int idCliente, int idProducto, int cantidad) {
        return ventaService.registrarVenta(idCliente, idProducto, cantidad);
    }

    public List<Venta> consultarVentas() {
        return ventaService.listarVentas();
    }

    public Optional<Venta> consultarVentaPorId(int idVenta) {
        return ventaService.buscarVentaPorId(idVenta);
    }

    public boolean modificarVenta(int idVenta, int idCliente, int idProducto,
                                  int cantidad, double total) {
        return ventaService.actualizarVenta(idVenta, idCliente, idProducto, cantidad, total);
    }

    public boolean darDeBajaVenta(int idVenta) {
        return ventaService.eliminarVenta(idVenta);
    }
}
