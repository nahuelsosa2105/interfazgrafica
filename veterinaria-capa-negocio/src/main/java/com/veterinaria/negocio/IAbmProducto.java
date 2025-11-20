package com.veterinaria.negocio;

import com.veterinaria.Producto;
import java.sql.SQLException;
import java.util.List;

public interface IAbmProducto {
    
    public Producto cargarProducto(Producto producto) throws SQLException;
    
    public Producto modificarProducto(Producto producto) throws SQLException;
    
    public void eliminarProducto(Producto producto) throws SQLException;
    
    public List<Producto> listarTodos();
    
    public Producto buscarPorCodigo(String codigo);
    
}

