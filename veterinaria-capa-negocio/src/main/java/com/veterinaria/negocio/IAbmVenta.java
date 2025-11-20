package com.veterinaria.negocio;

import com.veterinaria.Venta;
import java.sql.SQLException;
import java.util.List;

public interface IAbmVenta {
    
    public Venta cargarVenta(Venta venta) throws SQLException;
    
    public List<Venta> listarTodas();
    
}

