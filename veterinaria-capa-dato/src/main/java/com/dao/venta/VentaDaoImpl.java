package com.dao.venta;

import com.veterinaria.Venta;
import com.veterinaria.Producto;
import com.dao.conexion.ConexionDao;
import com.dao.producto.IProductoDao;
import com.dao.producto.ProductoDaoImpl;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VentaDaoImpl implements IVentaDao {
    
    private ConexionDao conn = new ConexionDao();
    private IProductoDao productoDao = new ProductoDaoImpl();
    
    @Override
    public void insertarVenta(Venta venta) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "INSERT INTO ventas (producto_id, cantidad, fecha, precio_final) VALUES (?, ?, ?, ?)";
        param.put(0, venta.getProducto().getId());
        param.put(1, venta.getCantidad());
        param.put(2, Date.valueOf(venta.getFecha()));
        param.put(3, venta.getPrecioFinal());
        int id = conn.ejecutarSqlconRetornoDeId(sql, param);
        venta.setId(id);
    }

    @Override
    public List<Venta> listarTodasLasVentas() {
        List<Venta> ventas = new ArrayList<Venta>();
        String sql = "SELECT * FROM ventas ORDER BY fecha DESC";
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSql(sql);
            if (rs != null) {
                List<Object[]> datosVentas = new ArrayList<>();
                
                while (rs.next()) {
                    int id = rs.getInt("id");
                    int productoId = rs.getInt("producto_id");
                    int cantidad = rs.getInt("cantidad");
                    java.sql.Date fecha = rs.getDate("fecha");
                    double precioFinal = rs.getDouble("precio_final");
                    
                    datosVentas.add(new Object[]{id, productoId, cantidad, fecha, precioFinal});
                }
                
                for (Object[] datos : datosVentas) {
                    int productoId = (Integer) datos[1];
                    Producto producto = productoDao.getProducto(productoId);
                    
                    if (producto != null) {
                        Venta venta = new Venta(
                            (Integer) datos[0],
                            producto,
                            (Integer) datos[2],
                            ((java.sql.Date) datos[3]).toLocalDate(),
                            (Double) datos[4]
                        );
                        ventas.add(venta);
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("listarTodasLasVentas: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar ResultSet: " + e.getMessage());
                }
            }
        }
        return ventas;
    }
    
    private Venta mapearVenta(ResultSet rs) throws SQLException {
        Producto producto = productoDao.getProducto(rs.getInt("producto_id"));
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

