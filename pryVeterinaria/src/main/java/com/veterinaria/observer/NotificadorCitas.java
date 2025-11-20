package com.veterinaria.observer;

import com.veterinaria.Cita;

public class NotificadorCitas implements Observer {
    @Override
    public void actualizar(String evento, Object datos) {
        if ("CITA_REGISTRADA".equals(evento) && datos instanceof Cita) {
            Cita cita = (Cita) datos;
            System.out.println("✓ Notificación: Nueva cita registrada para " + 
                             cita.getCliente().getNombre() + " " + cita.getCliente().getApellido() +
                             " con " + cita.getVeterinario().getNombre() + " " + 
                             cita.getVeterinario().getApellido() + " el " + cita.getFecha());
        }
    }
}


