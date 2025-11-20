package com.veterinaria.repository;

import com.veterinaria.Cita;
import com.veterinaria.Especialidad;
import com.veterinaria.database.ConexionBD;
import com.veterinaria.Cliente;
import com.veterinaria.Veterinario;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CitaRepository {
    private final ConexionBD conexionBD;
    private final ClienteRepository clienteRepository;
    private final VeterinarioRepository veterinarioRepository;

    public CitaRepository() {
        this.conexionBD = ConexionBD.getInstancia();
        this.clienteRepository = new ClienteRepository();
        this.veterinarioRepository = new VeterinarioRepository();
    }

    public void guardar(Cita cita) throws SQLException {
        String sql = "INSERT INTO citas (fecha, especialidad, cliente_id, veterinario_id, motivo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = conexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setDate(1, Date.valueOf(cita.getFecha()));
            stmt.setString(2, cita.getEspecialidad().name());
            stmt.setInt(3, cita.getCliente().getId());
            stmt.setInt(4, cita.getVeterinario().getId());
            stmt.setString(5, cita.getMotivo());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    cita.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Cita> listarTodas() throws SQLException {
        List<Cita> citas = new ArrayList<>();
        String sql = "SELECT * FROM citas ORDER BY fecha DESC";
        try (Connection conn = conexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                citas.add(mapearCita(rs));
            }
        }
        return citas;
    }

    private Cita mapearCita(ResultSet rs) throws SQLException {
        Cliente cliente = clienteRepository.buscarPorId(rs.getInt("cliente_id"));
        Veterinario veterinario = veterinarioRepository.buscarPorId(rs.getInt("veterinario_id"));
        if (cliente == null || veterinario == null) {
            throw new SQLException("Cliente o Veterinario no encontrado para la cita");
        }
        return new Cita(
            rs.getInt("id"),
            rs.getDate("fecha").toLocalDate(),
            Especialidad.valueOf(rs.getString("especialidad")),
            cliente,
            veterinario,
            rs.getString("motivo")
        );
    }
}


