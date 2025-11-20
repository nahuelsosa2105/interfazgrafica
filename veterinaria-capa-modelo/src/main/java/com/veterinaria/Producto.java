package com.veterinaria;

public class Producto {
    private Integer id;
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(Integer id, String codigo, String nombre, double precio, int stock) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public Producto(String codigo, String nombre, double precio, int stock) {
        this(null, codigo, nombre, precio, stock);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void setPrecio(double precio) { this.precio = precio; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return "Producto[" + codigo + "] " + nombre +
               " | $ " + String.format(java.util.Locale.US,"%.2f", precio) +
               " | Stock: " + stock;
    }
}


