package com.veterinaria;

import java.time.LocalDate;

public class Venta {
    private Integer id;
    private final Producto producto;
    private final int cantidad;
    private final LocalDate fecha;
    private final double precioFinal;

    public Venta(Integer id, Producto producto, int cantidad, LocalDate fecha, double precioFinal) {
        this.id = id;
        this.producto = producto;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.precioFinal = precioFinal;
    }

    public Venta(Producto producto, int cantidad, LocalDate fecha, double precioFinal) {
        this(null, producto, cantidad, fecha, precioFinal);
    }

    public Venta(Producto producto, int cantidad, LocalDate fecha) {
        this(null, producto, cantidad, fecha, producto.getPrecio() * cantidad);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public LocalDate getFecha() { return fecha; }
    public double getPrecioFinal() { return precioFinal; }

    @Override
    public String toString() {
        return "Venta: " + producto.getNombre() + " x " + cantidad + 
               " | Precio: $" + String.format(java.util.Locale.US, "%.2f", precioFinal) + 
               " (" + fecha + ")";
    }
}


