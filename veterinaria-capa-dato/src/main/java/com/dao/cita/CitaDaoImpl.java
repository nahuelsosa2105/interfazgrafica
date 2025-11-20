package com.dao.cita;

import com.veterinaria.Cita;
import com.veterinaria.Especialidad;
import com.veterinaria.Cliente;
import com.veterinaria.Veterinario;
import com.dao.conexion.ConexionDao;
import com.dao.cliente.IClienteDao;
import com.dao.cliente.ClienteDaoImpl;
import com.dao.veterinario.IVeterinarioDao;
import com.dao.veterinario.VeterinarioDaoImpl;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CitaDaoImpl implements ICitaDao {
    
    private ConexionDao conn = new ConexionDao();
    private IClienteDao clienteDao = new ClienteDaoImpl();
    private IVeterinarioDao veterinarioDao = new VeterinarioDaoImpl();
    
    @Override
    public void insertarCita(Cita cita) throws SQLException {
        HashMap<Integer,Object> param = new HashMap<Integer,Object>();
        String sql = "INSERT INTO citas (fecha, especialidad, cliente_id, veterinario_id, motivo) VALUES (?, ?, ?, ?, ?)";
        param.put(0, Date.valueOf(cita.getFecha()));
        param.put(1, cita.getEspecialidad().name());
        param.put(2, cita.getCliente().getId());
        param.put(3, cita.getVeterinario().getId());
        param.put(4, cita.getMotivo());
        int id = conn.ejecutarSqlconRetornoDeId(sql, param);
        cita.setId(id);
    }

    @Override
    public List<Cita> listarTodasLasCitas() {
        System.out.println("[CitaDaoImpl] ===== INICIO listarTodasLasCitas =====");
        List<Cita> citas = new ArrayList<Cita>();
        // Usar JOIN para obtener todos los datos en una sola consulta
        String sql = "SELECT c.id as cita_id, c.fecha, c.especialidad, c.motivo, " +
                     "cl.id as cliente_id, cl.nombre as cliente_nombre, cl.apellido as cliente_apellido, " +
                     "cl.dni as cliente_dni, cl.telefono as cliente_telefono, " +
                     "cl.direccion as cliente_direccion, cl.correo as cliente_correo, " +
                     "v.id as veterinario_id, v.matricula, v.nombre as veterinario_nombre, " +
                     "v.apellido as veterinario_apellido, v.dni as veterinario_dni, " +
                     "v.telefono as veterinario_telefono, v.direccion as veterinario_direccion " +
                     "FROM citas c " +
                     "INNER JOIN clientes cl ON c.cliente_id = cl.id " +
                     "INNER JOIN veterinarios v ON c.veterinario_id = v.id " +
                     "ORDER BY c.fecha DESC";
        ResultSet rs = null;
        Connection connection = null;
        Statement stmt = null;
        try {
            System.out.println("[CitaDaoImpl] Paso 1: Obteniendo conexión...");
            connection = conn.conexionDb();
            if (connection == null) {
                System.out.println("[CitaDaoImpl] ERROR: No se pudo establecer conexión con la base de datos");
                return citas;
            }
            System.out.println("[CitaDaoImpl] Paso 2: Conexión establecida. isClosed=" + connection.isClosed());
            
            System.out.println("[CitaDaoImpl] Paso 3: Configurando autoCommit...");
            connection.setAutoCommit(true);
            System.out.println("[CitaDaoImpl] Paso 4: Creando Statement...");
            stmt = connection.createStatement();
            System.out.println("[CitaDaoImpl] Paso 5: Statement creado. isClosed=" + stmt.isClosed());
            
            System.out.println("[CitaDaoImpl] Paso 6: Ejecutando consulta SQL...");
            System.out.println("[CitaDaoImpl] SQL: " + sql);
            rs = stmt.executeQuery(sql);
            System.out.println("[CitaDaoImpl] Paso 7: ResultSet obtenido. rs=" + (rs != null ? "NO NULL" : "NULL"));
            
            if (rs != null) {
                System.out.println("[CitaDaoImpl] Paso 8: Verificando estado del ResultSet...");
                try {
                    boolean isClosed = rs.isClosed();
                    System.out.println("[CitaDaoImpl] ResultSet.isClosed()=" + isClosed);
                } catch (SQLException e) {
                    System.out.println("[CitaDaoImpl] ERROR al verificar isClosed(): " + e.getMessage());
                }
            }
            
            // Leer y procesar los datos directamente del ResultSet
            // IMPORTANTE: Leer todo el ResultSet antes de cerrar cualquier recurso
            int filaContador = 0;
            System.out.println("[CitaDaoImpl] Paso 9: Iniciando lectura del ResultSet...");
            while (rs != null && rs.next()) {
                filaContador++;
                System.out.println("[CitaDaoImpl] Procesando fila #" + filaContador);
                try {
                    // Verificar estado del ResultSet antes de leer
                    try {
                        boolean isClosed = rs.isClosed();
                        if (isClosed) {
                            System.out.println("[CitaDaoImpl] ERROR: ResultSet está cerrado en fila #" + filaContador);
                            break;
                        }
                    } catch (SQLException e) {
                        System.out.println("[CitaDaoImpl] ERROR al verificar isClosed() en fila #" + filaContador + ": " + e.getMessage());
                        break;
                    }
                    
                    // Leer datos de la cita
                    System.out.println("[CitaDaoImpl] Fila #" + filaContador + ": Leyendo datos de la cita...");
                    int citaId = rs.getInt("cita_id");
                    System.out.println("[CitaDaoImpl] Fila #" + filaContador + ": cita_id=" + citaId);
                    java.sql.Date fecha = rs.getDate("fecha");
                    String especialidad = rs.getString("especialidad");
                    String motivo = rs.getString("motivo");
                    
                    // Leer datos del cliente
                    System.out.println("[CitaDaoImpl] Fila #" + filaContador + ": Leyendo datos del cliente...");
                    int clienteId = rs.getInt("cliente_id");
                    String clienteNombre = rs.getString("cliente_nombre");
                    String clienteApellido = rs.getString("cliente_apellido");
                    String clienteDni = rs.getString("cliente_dni");
                    String clienteTelefono = rs.getString("cliente_telefono");
                    String clienteDireccion = rs.getString("cliente_direccion");
                    String clienteCorreo = rs.getString("cliente_correo");
                    
                    // Leer datos del veterinario
                    System.out.println("[CitaDaoImpl] Fila #" + filaContador + ": Leyendo datos del veterinario...");
                    int veterinarioId = rs.getInt("veterinario_id");
                    String matricula = rs.getString("matricula");
                    String veterinarioNombre = rs.getString("veterinario_nombre");
                    String veterinarioApellido = rs.getString("veterinario_apellido");
                    String veterinarioDni = rs.getString("veterinario_dni");
                    String veterinarioTelefono = rs.getString("veterinario_telefono");
                    String veterinarioDireccion = rs.getString("veterinario_direccion");
                    
                    // Crear objetos directamente
                    System.out.println("[CitaDaoImpl] Fila #" + filaContador + ": Creando objetos...");
                    Cliente cliente = new Cliente(
                        clienteId,
                        clienteNombre,
                        clienteApellido,
                        clienteDni,
                        clienteTelefono,
                        clienteDireccion,
                        clienteCorreo
                    );
                    
                    Veterinario veterinario = new Veterinario(
                        veterinarioId,
                        matricula,
                        veterinarioNombre,
                        veterinarioApellido,
                        veterinarioDni,
                        veterinarioTelefono,
                        veterinarioDireccion
                    );
                    
                    Cita cita = new Cita(
                        citaId,
                        fecha.toLocalDate(),
                        Especialidad.valueOf(especialidad),
                        cliente,
                        veterinario,
                        motivo
                    );
                    
                    citas.add(cita);
                    System.out.println("[CitaDaoImpl] Fila #" + filaContador + ": Cita agregada exitosamente. Total citas: " + citas.size());
                } catch (SQLException e) {
                    System.out.println("[CitaDaoImpl] ERROR leyendo fila #" + filaContador + " del ResultSet:");
                    System.out.println("[CitaDaoImpl]   Mensaje: " + e.getMessage());
                    System.out.println("[CitaDaoImpl]   SQLState: " + e.getSQLState());
                    System.out.println("[CitaDaoImpl]   ErrorCode: " + e.getErrorCode());
                    System.out.println("[CitaDaoImpl]   StackTrace:");
                    e.printStackTrace();
                    // Continuar con la siguiente fila en lugar de romper
                } catch (Exception e) {
                    System.out.println("[CitaDaoImpl] ERROR creando objeto Cita en fila #" + filaContador + ":");
                    System.out.println("[CitaDaoImpl]   Mensaje: " + e.getMessage());
                    System.out.println("[CitaDaoImpl]   StackTrace:");
                    e.printStackTrace();
                    // Continuar con la siguiente fila
                }
            }
            System.out.println("[CitaDaoImpl] Paso 10: Finalizada lectura del ResultSet. Total filas procesadas: " + filaContador);
            System.out.println("[CitaDaoImpl] Total citas en lista: " + citas.size());
        } catch (SQLException e) {
            System.out.println("[CitaDaoImpl] ERROR SQLException en listarTodasLasCitas:");
            System.out.println("[CitaDaoImpl]   Mensaje: " + e.getMessage());
            System.out.println("[CitaDaoImpl]   SQLState: " + e.getSQLState());
            System.out.println("[CitaDaoImpl]   ErrorCode: " + e.getErrorCode());
            System.out.println("[CitaDaoImpl]   StackTrace:");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("[CitaDaoImpl] ERROR inesperado en listarTodasLasCitas:");
            System.out.println("[CitaDaoImpl]   Mensaje: " + e.getMessage());
            System.out.println("[CitaDaoImpl]   StackTrace:");
            e.printStackTrace();
        } finally {
            System.out.println("[CitaDaoImpl] ===== INICIO FINALLY: Cerrando recursos =====");
            // Cerrar recursos en orden inverso (ResultSet, Statement, Connection)
            // IMPORTANTE: Cerrar ResultSet primero, luego Statement, luego Connection
            // El orden es crítico: cerrar el Statement cierra automáticamente el ResultSet
            
            // Cerrar ResultSet
            if (rs != null) {
                try {
                    System.out.println("[CitaDaoImpl] Cerrando ResultSet...");
                    boolean wasClosed = rs.isClosed();
                    System.out.println("[CitaDaoImpl] ResultSet.isClosed() antes de close()=" + wasClosed);
                    rs.close();
                    System.out.println("[CitaDaoImpl] ResultSet cerrado exitosamente");
                } catch (SQLException e) {
                    System.out.println("[CitaDaoImpl] ERROR al cerrar ResultSet:");
                    System.out.println("[CitaDaoImpl]   Mensaje: " + e.getMessage());
                    System.out.println("[CitaDaoImpl]   SQLState: " + e.getSQLState());
                    System.out.println("[CitaDaoImpl]   ErrorCode: " + e.getErrorCode());
                }
                rs = null;
            } else {
                System.out.println("[CitaDaoImpl] ResultSet es NULL, no se necesita cerrar");
            }
            
            // Cerrar Statement
            if (stmt != null) {
                try {
                    System.out.println("[CitaDaoImpl] Cerrando Statement...");
                    boolean wasClosed = stmt.isClosed();
                    System.out.println("[CitaDaoImpl] Statement.isClosed() antes de close()=" + wasClosed);
                    stmt.close();
                    System.out.println("[CitaDaoImpl] Statement cerrado exitosamente");
                } catch (SQLException e) {
                    System.out.println("[CitaDaoImpl] ERROR al cerrar Statement:");
                    System.out.println("[CitaDaoImpl]   Mensaje: " + e.getMessage());
                    System.out.println("[CitaDaoImpl]   SQLState: " + e.getSQLState());
                    System.out.println("[CitaDaoImpl]   ErrorCode: " + e.getErrorCode());
                }
                stmt = null;
            } else {
                System.out.println("[CitaDaoImpl] Statement es NULL, no se necesita cerrar");
            }
            
            // Cerrar Connection
            if (connection != null) {
                try {
                    System.out.println("[CitaDaoImpl] Cerrando Connection...");
                    boolean wasClosed = connection.isClosed();
                    System.out.println("[CitaDaoImpl] Connection.isClosed() antes de close()=" + wasClosed);
                    connection.close();
                    System.out.println("[CitaDaoImpl] Connection cerrada exitosamente");
                } catch (SQLException e) {
                    System.out.println("[CitaDaoImpl] ERROR al cerrar Connection:");
                    System.out.println("[CitaDaoImpl]   Mensaje: " + e.getMessage());
                    System.out.println("[CitaDaoImpl]   SQLState: " + e.getSQLState());
                    System.out.println("[CitaDaoImpl]   ErrorCode: " + e.getErrorCode());
                }
                connection = null;
            } else {
                System.out.println("[CitaDaoImpl] Connection es NULL, no se necesita cerrar");
            }
            System.out.println("[CitaDaoImpl] ===== FIN FINALLY =====");
        }
        System.out.println("[CitaDaoImpl] ===== FIN listarTodasLasCitas. Retornando " + citas.size() + " citas =====");
        return citas;
    }
    
    private Cita mapearCita(ResultSet rs) throws SQLException {
        Cliente cliente = clienteDao.getCliente(rs.getInt("cliente_id"));
        Veterinario veterinario = veterinarioDao.getVeterinario(rs.getInt("veterinario_id"));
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

