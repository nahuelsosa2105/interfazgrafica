package com.dao.cliente;

import com.veterinaria.Cliente;
import com.dao.conexion.ConexionDao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ClienteDaoImpl implements IClienteDao {
    
    private ConexionDao conn = new ConexionDao();
    
    @Override
    public void insertarCliente(Cliente cliente) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "INSERT INTO clientes (nombre, apellido, dni, telefono, direccion, correo) VALUES (?, ?, ?, ?, ?, ?)";
        param.put(0, cliente.getNombre());
        param.put(1, cliente.getApellido());
        param.put(2, cliente.getDni());
        param.put(3, cliente.getTelefono());
        param.put(4, cliente.getDireccion());
        param.put(5, cliente.getCorreo());
        int id = conn.ejecutarSqlconRetornoDeId(sql, param);
        cliente.setId(id);
    }

    @Override
    public void modificarCliente(Cliente cliente) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "UPDATE clientes SET nombre=?, apellido=?, dni=?, telefono=?, direccion=?, correo=? WHERE id=?";
        param.put(0, cliente.getNombre());
        param.put(1, cliente.getApellido());
        param.put(2, cliente.getDni());
        param.put(3, cliente.getTelefono());
        param.put(4, cliente.getDireccion());
        param.put(5, cliente.getCorreo());
        param.put(6, cliente.getId());
        conn.ejecutarSqlConParametros(sql, param);
    }

    @Override
    public void eliminarCliente(int id) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "DELETE FROM clientes WHERE id=?";
        param.put(0, id);
        conn.ejecutarSqlConParametros(sql, param);
    }

    @Override
    public Cliente getCliente(int id) {
        Cliente cliente = null;
        HashMap<Integer,Object> filters = new HashMap<Integer,Object>();
        String sql = "SELECT * FROM clientes WHERE id=?";
        filters.put(0, id);
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSqlConParametros(sql, filters);
            if (rs != null && rs.next()) {
                cliente = mapearCliente(rs);
            }
        } catch (SQLException e) {
            System.out.println("getCliente: " + e.getMessage());
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar ResultSet: " + e.getMessage());
                }
            }
        }
        return cliente;
    }

    @Override
    public Cliente getClientePorDni(String dni) {
        Cliente cliente = null;
        HashMap<Integer,Object> filters = new HashMap<Integer,Object>();
        String sql = "SELECT * FROM clientes WHERE dni=?";
        filters.put(0, dni);
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSqlConParametros(sql, filters);
            if (rs != null && rs.next()) {
                cliente = mapearCliente(rs);
            }
        } catch (SQLException e) {
            System.out.println("getClientePorDni: " + e.getMessage());
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar ResultSet: " + e.getMessage());
                }
            }
        }
        return cliente;
    }

    @Override
    public List<Cliente> listarTodosLosClientes() {
        List<Cliente> clientes = new ArrayList<Cliente>();
        String sql = "SELECT * FROM clientes ORDER BY apellido, nombre";
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSql(sql);
            if (rs != null) {
                while (rs.next()) {
                    clientes.add(mapearCliente(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("listarTodosLosClientes: " + e.getMessage());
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
        return clientes;
    }
    
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
            rs.getInt("id"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("dni"),
            rs.getString("telefono"),
            rs.getString("direccion"),
            rs.getString("correo")
        );
        return cliente;
    }
}


