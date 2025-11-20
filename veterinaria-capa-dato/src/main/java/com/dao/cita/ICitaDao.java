package com.dao.cita;

import com.veterinaria.Cita;
import java.sql.SQLException;
import java.util.List;

public interface ICitaDao {
    
    public void insertarCita(Cita cita) throws SQLException;
    
    public List<Cita> listarTodasLasCitas();
    
}

