package com.veterinaria.negocio;

import com.veterinaria.Venta;
import com.dao.venta.IVentaDao;
import com.dao.venta.VentaDaoImpl;
import java.sql.SQLException;
import java.util.List;

public class AbmServicioVenta implements IAbmVenta {
    
    private IVentaDao iVentaDao = new VentaDaoImpl();
    
    @Override
    public Venta cargarVenta(Venta venta) throws SQLException {
        iVentaDao.insertarVenta(venta);
        return venta;
    }

    @Override
    public List<Venta> listarTodas() {
        return iVentaDao.listarTodasLasVentas();
    }
}

