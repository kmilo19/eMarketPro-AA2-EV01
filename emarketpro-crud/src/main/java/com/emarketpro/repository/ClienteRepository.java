package com.emarketpro.repository;

import com.emarketpro.model.Cliente;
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
 * Repositorio CRUD para la entidad Cliente.
 * Acceso a datos mediante JDBC con PreparedStatement.
 */
public class ClienteRepository {

    public Cliente insertar(Cliente nuevoCliente) {
        String sql = "INSERT INTO cliente (nombre_cliente, correo, telefono, activo) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, nuevoCliente.getNombreCliente());
            sentencia.setString(2, nuevoCliente.getCorreo());
            sentencia.setString(3, nuevoCliente.getTelefono());
            sentencia.setBoolean(4, true);

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo insertar el cliente.");
            }

            try (ResultSet llavesGeneradas = sentencia.getGeneratedKeys()) {
                if (llavesGeneradas.next()) {
                    nuevoCliente.setIdCliente(llavesGeneradas.getInt(1));
                }
            }
            nuevoCliente.setActivo(true);
            return nuevoCliente;

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar cliente: " + e.getMessage(), e);
        }
    }

    public List<Cliente> obtenerTodos() {
        String sql = "SELECT id_cliente, nombre_cliente, correo, telefono, activo " +
                     "FROM cliente WHERE activo = TRUE ORDER BY id_cliente";
        List<Cliente> listaClientes = new ArrayList<>();

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                listaClientes.add(mapearCliente(resultado));
            }
            return listaClientes;

        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar clientes: " + e.getMessage(), e);
        }
    }

    public Optional<Cliente> buscarPorId(int idCliente) {
        String sql = "SELECT id_cliente, nombre_cliente, correo, telefono, activo " +
                     "FROM cliente WHERE id_cliente = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCliente);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return Optional.of(mapearCliente(resultado));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar cliente por id: " + e.getMessage(), e);
        }
    }

    public boolean actualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre_cliente = ?, correo = ?, telefono = ? " +
                     "WHERE id_cliente = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, cliente.getNombreCliente());
            sentencia.setString(2, cliente.getCorreo());
            sentencia.setString(3, cliente.getTelefono());
            sentencia.setInt(4, cliente.getIdCliente());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar cliente: " + e.getMessage(), e);
        }
    }

    public boolean eliminarPorId(int idCliente) {
        String sql = "UPDATE cliente SET activo = FALSE WHERE id_cliente = ? AND activo = TRUE";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCliente);
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar cliente: " + e.getMessage(), e);
        }
    }

    private Cliente mapearCliente(ResultSet resultado) throws SQLException {
        return new Cliente(
            resultado.getInt("id_cliente"),
            resultado.getString("nombre_cliente"),
            resultado.getString("correo"),
            resultado.getString("telefono"),
            resultado.getBoolean("activo")
        );
    }
}
