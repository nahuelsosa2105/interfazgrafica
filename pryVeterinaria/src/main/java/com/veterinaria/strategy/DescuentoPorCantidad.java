package com.veterinaria.strategy;

public class DescuentoPorCantidad implements EstrategiaDescuento {
    private static final int CANTIDAD_MINIMA = 5;
    private static final double DESCUENTO = 0.10;

    @Override
    public double calcularPrecioFinal(double precioOriginal, int cantidad) {
        double total = precioOriginal * cantidad;
        if (cantidad >= CANTIDAD_MINIMA) {
            total = total * (1 - DESCUENTO);
        }
        return total;
    }
}


