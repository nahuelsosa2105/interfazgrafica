package com.veterinaria.strategy;

public class SinDescuento implements EstrategiaDescuento {
    @Override
    public double calcularPrecioFinal(double precioOriginal, int cantidad) {
        return precioOriginal * cantidad;
    }
}


