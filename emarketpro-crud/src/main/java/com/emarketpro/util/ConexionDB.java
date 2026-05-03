package com.emarketpro.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Clase utilitaria responsable de gestionar la conexion JDBC a la base de datos MySQL.
 * Carga las credenciales desde el archivo db.properties ubicado en src/main/resources.
 *
 * Estandar: UpperCamelCase para la clase, lowerCamelCase para metodos y variables.
 */
public class ConexionDB {

    private static final String ARCHIVO_PROPIEDADES = "db.properties";
    private static String urlBaseDatos;
    private static String usuario;
    private static String contrasena;
    private static String driver;

    // Bloque estatico: se ejecuta una sola vez al cargar la clase
    static {
        cargarPropiedades();
        registrarDriver();
    }

    /**
     * Carga las propiedades de conexion desde el archivo db.properties.
     */
    private static void cargarPropiedades() {
        Properties propiedades = new Properties();
        try (InputStream entrada = ConexionDB.class
                .getClassLoader()
                .getResourceAsStream(ARCHIVO_PROPIEDADES)) {

            if (entrada == null) {
                throw new RuntimeException(
                    "No se encontro el archivo " + ARCHIVO_PROPIEDADES +
                    " en src/main/resources. Copia db.properties.example como db.properties."
                );
            }

            propiedades.load(entrada);
            urlBaseDatos = propiedades.getProperty("db.url");
            usuario      = propiedades.getProperty("db.user");
            contrasena   = propiedades.getProperty("db.password");
            driver       = propiedades.getProperty("db.driver");

        } catch (IOException e) {
            throw new RuntimeException("Error leyendo " + ARCHIVO_PROPIEDADES, e);
        }
    }

    /**
     * Registra el driver JDBC de MySQL.
     */
    private static void registrarDriver() {
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "Driver JDBC no encontrado: " + driver +
                ". Verifica la dependencia mysql-connector-j en pom.xml.", e
            );
        }
    }

    /**
     * Obtiene una nueva conexion a la base de datos.
     * El cliente es responsable de cerrar la conexion (preferiblemente con try-with-resources).
     *
     * @return conexion JDBC activa
     * @throws SQLException si la conexion falla
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(urlBaseDatos, usuario, contrasena);
    }

    // Constructor privado: clase utilitaria, no debe instanciarse
    private ConexionDB() {
        throw new UnsupportedOperationException("Clase utilitaria, no instanciable");
    }
}
