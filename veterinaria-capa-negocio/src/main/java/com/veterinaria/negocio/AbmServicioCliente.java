package com.veterinaria.negocio;

import com.veterinaria.Cliente;
import com.dao.cliente.IClienteDao;
import com.dao.cliente.ClienteDaoImpl;
import java.sql.SQLException;
import java.util.List;

public class AbmServicioCliente implements IAbmCliente {
    
    private IClienteDao iClienteDao = new ClienteDaoImpl();
    
    @Override
    public Cliente cargarCliente(Cliente cliente) throws SQLException {
        Cliente c = iClienteDao.getClientePorDni(cliente.getDni());
        if (c == null) {
            iClienteDao.insertarCliente(cliente);
        } else {
            throw new SQLException("El cliente con DNI " + cliente.getDni() + " ya existe");
        }
        return cliente;
    }

    @Override
    public Cliente modificarCliente(Cliente cliente) throws SQLException {
        Cliente c = iClienteDao.getCliente(cliente.getId());
        if (c != null) {
            iClienteDao.modificarCliente(cliente);
        } else {
            throw new SQLException("El cliente no existe");
        }
        return cliente;
    }

    @Override
    public void eliminarCliente(Cliente cliente) throws SQLException {
        Cliente c = iClienteDao.getCliente(cliente.getId());
        if (c != null) {
            iClienteDao.eliminarCliente(cliente.getId());
        } else {
            throw new SQLException("El cliente no existe");
        }
    }

    @Override
    public List<Cliente> listarTodos() {
        return iClienteDao.listarTodosLosClientes();
    }
}

