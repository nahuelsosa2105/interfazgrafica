package com.dao.venta;

import com.veterinaria.Venta;
import java.sql.SQLException;
import java.util.List;

public interface IVentaDao {
    
    public void insertarVenta(Venta venta) throws SQLException;
    
    public List<Venta> listarTodasLasVentas();
    
}

