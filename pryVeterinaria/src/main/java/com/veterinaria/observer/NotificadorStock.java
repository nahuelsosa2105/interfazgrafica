package com.veterinaria.observer;

import com.veterinaria.Producto;

public class NotificadorStock implements Observer {
    private static final int STOCK_MINIMO = 5;

    @Override
    public void actualizar(String evento, Object datos) {
        if ("VENTA_REGISTRADA".equals(evento) && datos instanceof Producto) {
            Producto producto = (Producto) datos;
            if (producto.getStock() <= STOCK_MINIMO) {
                System.out.println("⚠ ALERTA: Stock bajo para " + producto.getNombre() + 
                                 " (Stock actual: " + producto.getStock() + ")");
            }
        }
    }
}


