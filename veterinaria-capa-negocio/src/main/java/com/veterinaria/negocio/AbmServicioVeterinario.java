package com.veterinaria.negocio;

import com.veterinaria.Veterinario;
import com.dao.veterinario.IVeterinarioDao;
import com.dao.veterinario.VeterinarioDaoImpl;
import java.sql.SQLException;
import java.util.List;

public class AbmServicioVeterinario implements IAbmVeterinario {
    
    private IVeterinarioDao iVeterinarioDao = new VeterinarioDaoImpl();
    
    @Override
    public Veterinario cargarVeterinario(Veterinario veterinario) throws SQLException {
        Veterinario v = iVeterinarioDao.getVeterinarioPorMatricula(veterinario.getMatricula());
        if (v == null) {
            iVeterinarioDao.insertarVeterinario(veterinario);
        } else {
            throw new SQLException("El veterinario con matrícula " + veterinario.getMatricula() + " ya existe");
        }
        return veterinario;
    }

    @Override
    public Veterinario modificarVeterinario(Veterinario veterinario) throws SQLException {
        Veterinario v = iVeterinarioDao.getVeterinario(veterinario.getId());
        if (v != null) {
            iVeterinarioDao.modificarVeterinario(veterinario);
        } else {
            throw new SQLException("El veterinario no existe");
        }
        return veterinario;
    }

    @Override
    public void eliminarVeterinario(Veterinario veterinario) throws SQLException {
        Veterinario v = iVeterinarioDao.getVeterinario(veterinario.getId());
        if (v != null) {
            iVeterinarioDao.eliminarVeterinario(veterinario.getId());
        } else {
            throw new SQLException("El veterinario no existe");
        }
    }

    @Override
    public List<Veterinario> listarTodos() {
        return iVeterinarioDao.listarTodosLosVeterinarios();
    }
}

