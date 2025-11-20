package com.veterinaria.negocio;

import com.veterinaria.Cliente;
import java.sql.SQLException;
import java.util.List;

public interface IAbmCliente {
    
    public Cliente cargarCliente(Cliente cliente) throws SQLException;
    
    public Cliente modificarCliente(Cliente cliente) throws SQLException;
    
    public void eliminarCliente(Cliente cliente) throws SQLException;
    
    public List<Cliente> listarTodos();
    
}

