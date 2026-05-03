package com.emarketpro.controller;

import com.emarketpro.model.Producto;
import com.emarketpro.service.ProductoService;

import java.util.List;
import java.util.Optional;

/**
 * Controlador para la entidad Producto.
 * Recibe solicitudes y delega en el servicio correspondiente.
 */
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController() {
        this.productoService = new ProductoService();
    }

    public Producto registrarProducto(String nombreArticulo, double precioUnitario, int cantidadStock) {
        return productoService.crearProducto(nombreArticulo, precioUnitario, cantidadStock);
    }

    public List<Producto> consultarProductos() {
        return productoService.listarProductos();
    }

    public Optional<Producto> consultarProductoPorId(int idProducto) {
        return productoService.buscarProductoPorId(idProducto);
    }

    public boolean modificarProducto(int idProducto, String nombreArticulo,
                                     double precioUnitario, int cantidadStock) {
        return productoService.actualizarProducto(idProducto, nombreArticulo,
                                                  precioUnitario, cantidadStock);
    }

    public boolean darDeBajaProducto(int idProducto) {
        return productoService.eliminarProducto(idProducto);
    }
}
