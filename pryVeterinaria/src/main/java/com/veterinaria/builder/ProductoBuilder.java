package com.veterinaria.builder;

import com.veterinaria.Producto;

public class ProductoBuilder {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public ProductoBuilder codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    public ProductoBuilder nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public ProductoBuilder precio(double precio) {
        this.precio = precio;
        return this;
    }

    public ProductoBuilder stock(int stock) {
        this.stock = stock;
        return this;
    }

    public Producto build() {
        return new Producto(codigo, nombre, precio, stock);
    }
}


