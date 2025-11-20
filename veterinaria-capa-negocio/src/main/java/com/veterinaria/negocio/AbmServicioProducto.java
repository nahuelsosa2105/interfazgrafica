package com.veterinaria.negocio;

import com.veterinaria.Producto;
import com.dao.producto.IProductoDao;
import com.dao.producto.ProductoDaoImpl;
import java.sql.SQLException;
import java.util.List;

public class AbmServicioProducto implements IAbmProducto {
    
    private IProductoDao iProductoDao = new ProductoDaoImpl();
    
    @Override
    public Producto cargarProducto(Producto producto) throws SQLException {
        Producto p = iProductoDao.getProductoPorCodigo(producto.getCodigo());
        if (p == null) {
            iProductoDao.insertarProducto(producto);
        } else {
            throw new SQLException("El producto con código " + producto.getCodigo() + " ya existe");
        }
        return producto;
    }

    @Override
    public Producto modificarProducto(Producto producto) throws SQLException {
        Producto p = iProductoDao.getProducto(producto.getId());
        if (p != null) {
            iProductoDao.modificarProducto(producto);
        } else {
            throw new SQLException("El producto no existe");
        }
        return producto;
    }

    @Override
    public void eliminarProducto(Producto producto) throws SQLException {
        Producto p = iProductoDao.getProducto(producto.getId());
        if (p != null) {
            iProductoDao.eliminarProducto(producto.getId());
        } else {
            throw new SQLException("El producto no existe");
        }
    }

    @Override
    public List<Producto> listarTodos() {
        return iProductoDao.listarTodosLosProductos();
    }

    @Override
    public Producto buscarPorCodigo(String codigo) {
        return iProductoDao.getProductoPorCodigo(codigo);
    }
}

