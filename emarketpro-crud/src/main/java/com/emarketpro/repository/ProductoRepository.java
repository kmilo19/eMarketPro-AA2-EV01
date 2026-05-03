package com.emarketpro.repository;

import com.emarketpro.model.Producto;
import com.emarketpro.util.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio CRUD para la entidad Producto.
 * Acceso a datos mediante JDBC con PreparedStatement (prevencion de SQL Injection).
 */
public class ProductoRepository {

    public Producto insertar(Producto nuevoProducto) {
        String sql = "INSERT INTO producto (nombre_articulo, precio_unitario, cantidad_stock, activo) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, nuevoProducto.getNombreArticulo());
            sentencia.setDouble(2, nuevoProducto.getPrecioUnitario());
            sentencia.setInt(3, nuevoProducto.getCantidadStock());
            sentencia.setBoolean(4, true);

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo insertar el producto.");
            }

            try (ResultSet llavesGeneradas = sentencia.getGeneratedKeys()) {
                if (llavesGeneradas.next()) {
                    nuevoProducto.setIdProducto(llavesGeneradas.getInt(1));
                }
            }
            nuevoProducto.setActivo(true);
            return nuevoProducto;

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar producto: " + e.getMessage(), e);
        }
    }

    public List<Producto> obtenerTodos() {
        String sql = "SELECT id_producto, nombre_articulo, precio_unitario, cantidad_stock, activo " +
                     "FROM producto WHERE activo = TRUE ORDER BY id_producto";
        List<Producto> listaProductos = new ArrayList<>();

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                listaProductos.add(mapearProducto(resultado));
            }
            return listaProductos;

        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar productos: " + e.getMessage(), e);
        }
    }

    public Optional<Producto> buscarPorId(int idProducto) {
        String sql = "SELECT id_producto, nombre_articulo, precio_unitario, cantidad_stock, activo " +
                     "FROM producto WHERE id_producto = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idProducto);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return Optional.of(mapearProducto(resultado));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar producto por id: " + e.getMessage(), e);
        }
    }

    public boolean actualizar(Producto producto) {
        String sql = "UPDATE producto SET nombre_articulo = ?, precio_unitario = ?, cantidad_stock = ? " +
                     "WHERE id_producto = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, producto.getNombreArticulo());
            sentencia.setDouble(2, producto.getPrecioUnitario());
            sentencia.setInt(3, producto.getCantidadStock());
            sentencia.setInt(4, producto.getIdProducto());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar producto: " + e.getMessage(), e);
        }
    }

    public boolean eliminarPorId(int idProducto) {
        String sql = "UPDATE producto SET activo = FALSE WHERE id_producto = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idProducto);
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar producto: " + e.getMessage(), e);
        }
    }

    private Producto mapearProducto(ResultSet resultado) throws SQLException {
        return new Producto(
            resultado.getInt("id_producto"),
            resultado.getString("nombre_articulo"),
            resultado.getDouble("precio_unitario"),
            resultado.getInt("cantidad_stock"),
            resultado.getBoolean("activo")
        );
    }
}
