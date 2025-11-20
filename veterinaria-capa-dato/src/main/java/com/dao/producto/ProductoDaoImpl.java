package com.dao.producto;

import com.veterinaria.Producto;
import com.dao.conexion.ConexionDao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ProductoDaoImpl implements IProductoDao {
    
    private ConexionDao conn = new ConexionDao();
    
    @Override
    public void insertarProducto(Producto producto) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "INSERT INTO productos (codigo, nombre, precio, stock) VALUES (?, ?, ?, ?)";
        param.put(0, producto.getCodigo());
        param.put(1, producto.getNombre());
        param.put(2, producto.getPrecio());
        param.put(3, producto.getStock());
        int id = conn.ejecutarSqlconRetornoDeId(sql, param);
        producto.setId(id);
    }

    @Override
    public void modificarProducto(Producto producto) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "UPDATE productos SET codigo=?, nombre=?, precio=?, stock=? WHERE id=?";
        param.put(0, producto.getCodigo());
        param.put(1, producto.getNombre());
        param.put(2, producto.getPrecio());
        param.put(3, producto.getStock());
        param.put(4, producto.getId());
        conn.ejecutarSqlConParametros(sql, param);
    }

    @Override
    public void eliminarProducto(int id) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "DELETE FROM productos WHERE id=?";
        param.put(0, id);
        conn.ejecutarSqlConParametros(sql, param);
    }

    @Override
    public Producto getProducto(int id) {
        Producto producto = null;
        HashMap<Integer,Object> filters = new HashMap<Integer,Object>();
        String sql = "SELECT * FROM productos WHERE id=?";
        filters.put(0, id);
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSqlConParametros(sql, filters);
            if (rs != null && rs.next()) {
                producto = mapearProducto(rs);
            }
        } catch (SQLException e) {
            System.out.println("getProducto: " + e.getMessage());
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar ResultSet: " + e.getMessage());
                }
            }
        }
        return producto;
    }

    @Override
    public Producto getProductoPorCodigo(String codigo) {
        Producto producto = null;
        HashMap<Integer,Object> filters = new HashMap<Integer,Object>();
        String sql = "SELECT * FROM productos WHERE codigo=?";
        filters.put(0, codigo);
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSqlConParametros(sql, filters);
            if (rs != null && rs.next()) {
                producto = mapearProducto(rs);
            }
        } catch (SQLException e) {
            System.out.println("getProductoPorCodigo: " + e.getMessage());
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar ResultSet: " + e.getMessage());
                }
            }
        }
        return producto;
    }

    @Override
    public List<Producto> listarTodosLosProductos() {
        List<Producto> productos = new ArrayList<Producto>();
        String sql = "SELECT * FROM productos ORDER BY nombre";
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSql(sql);
            if (rs != null) {
                while (rs.next()) {
                    productos.add(mapearProducto(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("listarTodosLosProductos: " + e.getMessage());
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
        return productos;
    }
    
    private Producto mapearProducto(ResultSet rs) throws SQLException {
        return new Producto(
            rs.getInt("id"),
            rs.getString("codigo"),
            rs.getString("nombre"),
            rs.getDouble("precio"),
            rs.getInt("stock")
        );
    }
}

