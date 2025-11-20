package com.dao.veterinario;

import com.veterinaria.Veterinario;
import com.dao.conexion.ConexionDao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VeterinarioDaoImpl implements IVeterinarioDao {
    
    private ConexionDao conn = new ConexionDao();
    
    @Override
    public void insertarVeterinario(Veterinario veterinario) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "INSERT INTO veterinarios (matricula, nombre, apellido, dni, telefono, direccion) VALUES (?, ?, ?, ?, ?, ?)";
        param.put(0, veterinario.getMatricula());
        param.put(1, veterinario.getNombre());
        param.put(2, veterinario.getApellido());
        param.put(3, veterinario.getDni());
        param.put(4, veterinario.getTelefono());
        param.put(5, veterinario.getDireccion());
        int id = conn.ejecutarSqlconRetornoDeId(sql, param);
        veterinario.setId(id);
    }

    @Override
    public void modificarVeterinario(Veterinario veterinario) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "UPDATE veterinarios SET matricula=?, nombre=?, apellido=?, dni=?, telefono=?, direccion=? WHERE id=?";
        param.put(0, veterinario.getMatricula());
        param.put(1, veterinario.getNombre());
        param.put(2, veterinario.getApellido());
        param.put(3, veterinario.getDni());
        param.put(4, veterinario.getTelefono());
        param.put(5, veterinario.getDireccion());
        param.put(6, veterinario.getId());
        conn.ejecutarSqlConParametros(sql, param);
    }

    @Override
    public void eliminarVeterinario(int id) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "DELETE FROM veterinarios WHERE id=?";
        param.put(0, id);
        conn.ejecutarSqlConParametros(sql, param);
    }

    @Override
    public Veterinario getVeterinario(int id) {
        Veterinario veterinario = null;
        HashMap<Integer,Object> filters = new HashMap<Integer,Object>();
        String sql = "SELECT * FROM veterinarios WHERE id=?";
        filters.put(0, id);
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSqlConParametros(sql, filters);
            if (rs != null && rs.next()) {
                veterinario = mapearVeterinario(rs);
            }
        } catch (SQLException e) {
            System.out.println("getVeterinario: " + e.getMessage());
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar ResultSet: " + e.getMessage());
                }
            }
        }
        return veterinario;
    }

    @Override
    public Veterinario getVeterinarioPorMatricula(String matricula) {
        Veterinario veterinario = null;
        HashMap<Integer,Object> filters = new HashMap<Integer,Object>();
        String sql = "SELECT * FROM veterinarios WHERE matricula=?";
        filters.put(0, matricula);
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSqlConParametros(sql, filters);
            if (rs != null && rs.next()) {
                veterinario = mapearVeterinario(rs);
            }
        } catch (SQLException e) {
            System.out.println("getVeterinarioPorMatricula: " + e.getMessage());
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar ResultSet: " + e.getMessage());
                }
            }
        }
        return veterinario;
    }

    @Override
    public List<Veterinario> listarTodosLosVeterinarios() {
        List<Veterinario> veterinarios = new ArrayList<Veterinario>();
        String sql = "SELECT * FROM veterinarios ORDER BY apellido, nombre";
        ResultSet rs = null;
        try {
            rs = conn.ejecutarConsultaSql(sql);
            if (rs != null) {
                while (rs.next()) {
                    veterinarios.add(mapearVeterinario(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("listarTodosLosVeterinarios: " + e.getMessage());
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
        return veterinarios;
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

