package com.veterinaria.repository;

import com.veterinaria.Veterinario;
import com.veterinaria.database.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeterinarioRepository {
    private final ConexionBD conexionBD;

    public VeterinarioRepository() {
        this.conexionBD = ConexionBD.getInstancia();
    }

    public void guardar(Veterinario veterinario) throws SQLException {
        String sql = "INSERT INTO veterinarios (matricula, nombre, apellido, dni, telefono, direccion) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = conexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, veterinario.getMatricula());
            stmt.setString(2, veterinario.getNombre());
            stmt.setString(3, veterinario.getApellido());
            stmt.setString(4, veterinario.getDni());
            stmt.setString(5, veterinario.getTelefono());
            stmt.setString(6, veterinario.getDireccion());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    veterinario.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Veterinario> listarTodos() throws SQLException {
        List<Veterinario> veterinarios = new ArrayList<>();
        String sql = "SELECT * FROM veterinarios ORDER BY apellido, nombre";
        try (Connection conn = conexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                veterinarios.add(mapearVeterinario(rs));
            }
        }
        return veterinarios;
    }

    public Veterinario buscarPorId(Integer id) throws SQLException {
        String sql = "SELECT * FROM veterinarios WHERE id = ?";
        try (Connection conn = conexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearVeterinario(rs);
                }
            }
        }
        return null;
    }

    private Veterinario mapearVeterinario(ResultSet rs) throws SQLException {
        return new Veterinario(
            rs.getInt("id"),
            rs.getString("matricula"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("dni"),
            rs.getString("telefono"),
            rs.getString("direccion")
        );
    }
}


