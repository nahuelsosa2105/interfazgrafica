package com.dao.cliente;

import com.veterinaria.Cliente;
import java.sql.SQLException;
import java.util.List;

public interface IClienteDao {
    
    public void insertarCliente(Cliente cliente) throws SQLException;
    
    public void modificarCliente(Cliente cliente) throws SQLException;
    
    public void eliminarCliente(int id) throws SQLException;
    
    public Cliente getCliente(int id);
    
    public Cliente getClientePorDni(String dni);
    
    public List<Cliente> listarTodosLosClientes();
    
}


