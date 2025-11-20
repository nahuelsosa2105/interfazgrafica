package com.veterinaria.negocio;

import com.veterinaria.Cita;
import java.sql.SQLException;
import java.util.List;

public interface IAbmCita {
    
    public Cita cargarCita(Cita cita) throws SQLException;
    
    public List<Cita> listarTodas();
    
}

