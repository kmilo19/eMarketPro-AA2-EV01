package com.emarketpro.service;

import com.emarketpro.model.Producto;
import com.emarketpro.repository.ProductoRepository;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que encapsula la logica de negocio relacionada con productos.
 * Valida los datos antes de delegar la persistencia al repositorio.
 */
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService() {
        this.productoRepository = new ProductoRepository();
    }

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public Producto crearProducto(String nombreArticulo, double precioUnitario, int cantidadStock) {
        validarNombre(nombreArticulo);
        validarPrecio(precioUnitario);
        validarStock(cantidadStock);

        Producto nuevoProducto = new Producto(nombreArticulo.trim(), precioUnitario, cantidadStock);
        return productoRepository.insertar(nuevoProducto);
    }

    public List<Producto> listarProductos() {
        return productoRepository.obtenerTodos();
    }

    public Optional<Producto> buscarProductoPorId(int idProducto) {
        if (idProducto <= 0) {
            throw new IllegalArgumentException("El id del producto debe ser mayor a cero.");
        }
        return productoRepository.buscarPorId(idProducto);
    }

    public boolean actualizarProducto(int idProducto, String nombreArticulo,
                                      double precioUnitario, int cantidadStock) {
        if (idProducto <= 0) {
            throw new IllegalArgumentException("El id del producto debe ser mayor a cero.");
        }
        validarNombre(nombreArticulo);
        validarPrecio(precioUnitario);
        validarStock(cantidadStock);

        Producto producto = new Producto(idProducto, nombreArticulo.trim(),
                                         precioUnitario, cantidadStock, true);
        return productoRepository.actualizar(producto);
    }

    public boolean eliminarProducto(int idProducto) {
        if (idProducto <= 0) {
            throw new IllegalArgumentException("El id del producto debe ser mayor a cero.");
        }
        return productoRepository.eliminarPorId(idProducto);
    }

    private void validarNombre(String nombreArticulo) {
        if (nombreArticulo == null || nombreArticulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del articulo no puede estar vacio.");
        }
        if (nombreArticulo.length() > 100) {
            throw new IllegalArgumentException("El nombre del articulo excede 100 caracteres.");
        }
    }

    private void validarPrecio(double precioUnitario) {
        if (precioUnitario < 0) {
            throw new IllegalArgumentException("El precio unitario no puede ser negativo.");
        }
    }

    private void validarStock(int cantidadStock) {
        if (cantidadStock < 0) {
            throw new IllegalArgumentException("La cantidad en stock no puede ser negativa.");
        }
    }
}
