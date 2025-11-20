package com.veterinaria.repository;

import com.veterinaria.Venta;
import com.veterinaria.database.ConexionBD;
import com.veterinaria.Producto;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VentaRepository {
    private final ConexionBD conexionBD;
    private final ProductoRepository productoRepository;

    public VentaRepository() {
        this.conexionBD = ConexionBD.getInstancia();
        this.productoRepository = new ProductoRepository();
    }

    public void guardar(Venta venta) throws SQLException {
        String sql = "INSERT INTO ventas (producto_id, cantidad, fecha, precio_final) VALUES (?, ?, ?, ?)";
        try (Connection conn = conexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, venta.getProducto().getId());
            stmt.setInt(2, venta.getCantidad());
            stmt.setDate(3, Date.valueOf(venta.getFecha()));
            stmt.setDouble(4, venta.getPrecioFinal());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    venta.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Venta> listarTodas() throws SQLException {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM ventas ORDER BY fecha DESC";
        try (Connection conn = conexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                ventas.add(mapearVenta(rs));
            }
        }
        return ventas;
    }

    private Venta mapearVenta(ResultSet rs) throws SQLException {
        Producto producto = productoRepository.buscarPorId(rs.getInt("producto_id"));
        if (producto == null) {
            throw new SQLException("Producto no encontrado para la venta");
        }
        return new Venta(
            rs.getInt("id"),
            producto,
            rs.getInt("cantidad"),
            rs.getDate("fecha").toLocalDate(),
            rs.getDouble("precio_final")
        );
    }
}


