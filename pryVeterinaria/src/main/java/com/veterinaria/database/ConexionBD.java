package com.veterinaria.database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {
    private static ConexionBD instancia;
    private Connection conexion;
    private String url;
    private String usuario;
    private String password;

    private ConexionBD() {
        cargarConfiguracion();
    }

    public static ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    private void cargarConfiguracion() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("database.properties")) {
            if (input == null) {
                System.out.println("No se encontró database.properties, usando valores por defecto");
                url = "jdbc:mysql://localhost:3306/veterinaria?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
                usuario = "root";
                password = "";
                return;
            }
            Properties prop = new Properties();
            prop.load(input);
            url = prop.getProperty("db.url");
            usuario = prop.getProperty("db.user");
            password = prop.getProperty("db.password");
        } catch (Exception e) {
            System.out.println("Error al cargar configuración: " + e.getMessage());
            url = "jdbc:mysql://localhost:3306/veterinaria?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
            usuario = "root";
            password = "";
        }
    }

    public Connection obtenerConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexion = DriverManager.getConnection(url, usuario, password);
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver MySQL no encontrado", e);
            }
        }
        return conexion;
    }

    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}


