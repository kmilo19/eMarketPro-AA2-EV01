package com.emarketpro;

import com.emarketpro.controller.ClienteController;
import com.emarketpro.controller.ProductoController;
import com.emarketpro.controller.VentaController;
import com.emarketpro.model.Cliente;
import com.emarketpro.model.Producto;
import com.emarketpro.model.Venta;

import java.util.List;
import java.util.Optional;

/**
 * Clase principal de la aplicacion eMarketPro.
 * Demuestra las operaciones CRUD sobre las entidades Producto, Cliente y Venta.
 *
 * Evidencia GA7-220501096-AA2-EV01 - SENA
 */
public class Main {

    private static final ProductoController productoController = new ProductoController();
    private static final ClienteController clienteController = new ClienteController();
    private static final VentaController ventaController = new VentaController();

    public static void main(String[] args) {
        imprimirEncabezado("INICIO eMarketPro - Demo CRUD");

        ejecutarDemoProducto();
        ejecutarDemoCliente();
        ejecutarDemoVenta();

        imprimirEncabezado("FIN eMarketPro - Pruebas CRUD finalizadas con exito");
    }

    private static void ejecutarDemoProducto() {
        imprimirSubtitulo("DEMO PRODUCTO");

        // CREATE
        Producto nuevoProducto = productoController.registrarProducto(
            "Webcam Logitech C920", 380000.00, 20);
        System.out.println("[CREATE] Producto registrado: " + nuevoProducto);

        // READ all
        System.out.println("\n[READ all] Listado de productos activos:");
        List<Producto> listaProductos = productoController.consultarProductos();
        listaProductos.forEach(p -> System.out.println("  - " + p));

        // READ by id
        Optional<Producto> productoEncontrado =
            productoController.consultarProductoPorId(nuevoProducto.getIdProducto());
        productoEncontrado.ifPresent(p ->
            System.out.println("\n[READ by id] Producto id=" + p.getIdProducto() + ": " + p));

        // UPDATE
        boolean actualizado = productoController.modificarProducto(
            nuevoProducto.getIdProducto(), "Webcam Logitech C920 HD", 395000.00, 18);
        System.out.println("\n[UPDATE] Actualizacion exitosa: " + actualizado);

        // DELETE logico
        boolean eliminado = productoController.darDeBajaProducto(nuevoProducto.getIdProducto());
        System.out.println("[DELETE logico] Producto dado de baja: " + eliminado);

        // Verificacion: ya no aparece en el listado
        System.out.println("\n[VERIFICACION] Listado despues del borrado logico:");
        productoController.consultarProductos()
            .forEach(p -> System.out.println("  - " + p));
    }

    private static void ejecutarDemoCliente() {
        imprimirSubtitulo("DEMO CLIENTE");

        // CREATE
        Cliente nuevoCliente = clienteController.registrarCliente(
            "Maria Fernanda Lopez", "maria.lopez@example.com", "3045556677");
        System.out.println("[CREATE] Cliente registrado: " + nuevoCliente);

        // READ all
        System.out.println("\n[READ all] Listado de clientes activos:");
        List<Cliente> listaClientes = clienteController.consultarClientes();
        listaClientes.forEach(c -> System.out.println("  - " + c));

        // READ by id
        Optional<Cliente> clienteEncontrado =
            clienteController.consultarClientePorId(nuevoCliente.getIdCliente());
        clienteEncontrado.ifPresent(c ->
            System.out.println("\n[READ by id] Cliente id=" + c.getIdCliente() + ": " + c));

        // UPDATE
        boolean actualizado = clienteController.modificarCliente(
            nuevoCliente.getIdCliente(), "Maria Fernanda Lopez Restrepo",
            "maria.lopez@example.com", "3045550000");
        System.out.println("\n[UPDATE] Actualizacion exitosa: " + actualizado);

        // DELETE logico
        boolean eliminado = clienteController.darDeBajaCliente(nuevoCliente.getIdCliente());
        System.out.println("[DELETE logico] Cliente dado de baja: " + eliminado);
    }

    private static void ejecutarDemoVenta() {
        imprimirSubtitulo("DEMO VENTA");

        // CREATE - usa cliente y producto que ya existen del seed
        Venta nuevaVenta = ventaController.registrarVenta(1, 2, 4);
        System.out.println("[CREATE] Venta registrada: " + nuevaVenta);

        // READ all
        System.out.println("\n[READ all] Listado de ventas activas:");
        List<Venta> listaVentas = ventaController.consultarVentas();
        listaVentas.forEach(v -> System.out.println("  - " + v));

        // READ by id
        Optional<Venta> ventaEncontrada =
            ventaController.consultarVentaPorId(nuevaVenta.getIdVenta());
        ventaEncontrada.ifPresent(v ->
            System.out.println("\n[READ by id] Venta id=" + v.getIdVenta() + ": " + v));

        // UPDATE
        boolean actualizada = ventaController.modificarVenta(
            nuevaVenta.getIdVenta(), 1, 2, 5, 225000.00);
        System.out.println("\n[UPDATE] Actualizacion exitosa: " + actualizada);

        // DELETE logico
        boolean eliminada = ventaController.darDeBajaVenta(nuevaVenta.getIdVenta());
        System.out.println("[DELETE logico] Venta dada de baja: " + eliminada);
    }

    private static void imprimirEncabezado(String texto) {
        String separador = "=".repeat(70);
        System.out.println("\n" + separador);
        System.out.println("  " + texto);
        System.out.println(separador);
    }

    private static void imprimirSubtitulo(String texto) {
        System.out.println("\n--- " + texto + " ---");
    }
}
