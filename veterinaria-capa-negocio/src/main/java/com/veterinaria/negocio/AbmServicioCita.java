package com.veterinaria.negocio;

import com.veterinaria.Cita;
import com.dao.cita.ICitaDao;
import com.dao.cita.CitaDaoImpl;
import java.sql.SQLException;
import java.util.List;

public class AbmServicioCita implements IAbmCita {
    
    private ICitaDao iCitaDao = new CitaDaoImpl();
    
    @Override
    public Cita cargarCita(Cita cita) throws SQLException {
        iCitaDao.insertarCita(cita);
        return cita;
    }

    @Override
    public List<Cita> listarTodas() {
        return iCitaDao.listarTodasLasCitas();
    }
}

