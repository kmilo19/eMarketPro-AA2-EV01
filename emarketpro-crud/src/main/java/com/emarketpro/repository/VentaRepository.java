package com.emarketpro.repository;

import com.emarketpro.model.Venta;
import com.emarketpro.util.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio CRUD para la entidad Venta.
 * Maneja relaciones con Cliente y Producto a traves de claves foraneas.
 */
public class VentaRepository {

    public Venta insertar(Venta nuevaVenta) {
        String sql = "INSERT INTO venta (id_cliente, id_producto, cantidad, total, activo) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setInt(1, nuevaVenta.getIdCliente());
            sentencia.setInt(2, nuevaVenta.getIdProducto());
            sentencia.setInt(3, nuevaVenta.getCantidad());
            sentencia.setDouble(4, nuevaVenta.getTotal());
            sentencia.setBoolean(5, true);

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo insertar la venta.");
            }

            try (ResultSet llavesGeneradas = sentencia.getGeneratedKeys()) {
                if (llavesGeneradas.next()) {
                    nuevaVenta.setIdVenta(llavesGeneradas.getInt(1));
                }
            }
            nuevaVenta.setActivo(true);
            return nuevaVenta;

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar venta: " + e.getMessage(), e);
        }
    }

    public List<Venta> obtenerTodos() {
        String sql = "SELECT id_venta, id_cliente, id_producto, cantidad, total, fecha_venta, activo " +
                     "FROM venta WHERE activo = TRUE ORDER BY id_venta";
        List<Venta> listaVentas = new ArrayList<>();

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                listaVentas.add(mapearVenta(resultado));
            }
            return listaVentas;

        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar ventas: " + e.getMessage(), e);
        }
    }

    public Optional<Venta> buscarPorId(int idVenta) {
        String sql = "SELECT id_venta, id_cliente, id_producto, cantidad, total, fecha_venta, activo " +
                     "FROM venta WHERE id_venta = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idVenta);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return Optional.of(mapearVenta(resultado));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar venta por id: " + e.getMessage(), e);
        }
    }

    public boolean actualizar(Venta venta) {
        String sql = "UPDATE venta SET id_cliente = ?, id_producto = ?, cantidad = ?, total = ? " +
                     "WHERE id_venta = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, venta.getIdCliente());
            sentencia.setInt(2, venta.getIdProducto());
            sentencia.setInt(3, venta.getCantidad());
            sentencia.setDouble(4, venta.getTotal());
            sentencia.setInt(5, venta.getIdVenta());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar venta: " + e.getMessage(), e);
        }
    }

    public boolean eliminarPorId(int idVenta) {
        String sql = "UPDATE venta SET activo = FALSE WHERE id_venta = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idVenta);
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar venta: " + e.getMessage(), e);
        }
    }

    private Venta mapearVenta(ResultSet resultado) throws SQLException {
        Timestamp fechaVentaTimestamp = resultado.getTimestamp("fecha_venta");
        return new Venta(
            resultado.getInt("id_venta"),
            resultado.getInt("id_cliente"),
            resultado.getInt("id_producto"),
            resultado.getInt("cantidad"),
            resultado.getDouble("total"),
            fechaVentaTimestamp != null ? fechaVentaTimestamp.toLocalDateTime() : null,
            resultado.getBoolean("activo")
        );
    }
}
