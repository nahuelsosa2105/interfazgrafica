package com.dao.producto;

import com.veterinaria.Producto;
import java.sql.SQLException;
import java.util.List;

public interface IProductoDao {
    
    public void insertarProducto(Producto producto) throws SQLException;
    
    public void modificarProducto(Producto producto) throws SQLException;
    
    public void eliminarProducto(int id) throws SQLException;
    
    public Producto getProducto(int id);
    
    public Producto getProductoPorCodigo(String codigo);
    
    public List<Producto> listarTodosLosProductos();
    
}

