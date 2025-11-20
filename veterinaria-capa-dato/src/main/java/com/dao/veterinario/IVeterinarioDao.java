package com.dao.veterinario;

import com.veterinaria.Veterinario;
import java.sql.SQLException;
import java.util.List;

public interface IVeterinarioDao {
    
    public void insertarVeterinario(Veterinario veterinario) throws SQLException;
    
    public void modificarVeterinario(Veterinario veterinario) throws SQLException;
    
    public void eliminarVeterinario(int id) throws SQLException;
    
    public Veterinario getVeterinario(int id);
    
    public Veterinario getVeterinarioPorMatricula(String matricula);
    
    public List<Veterinario> listarTodosLosVeterinarios();
    
}

