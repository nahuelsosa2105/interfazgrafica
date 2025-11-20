package com.veterinaria;

public class Cliente extends Persona {
    private Integer id;
    private String correo;

    public Cliente(Integer id, String nombre, String apellido, String dni, String telefono, String direccion, String correo) {
        super(nombre, apellido, dni, telefono, direccion);
        this.id = id;
        this.correo = correo;
    }

    public Cliente(String nombre, String apellido, String dni, String telefono, String direccion, String correo) {
        this(null, nombre, apellido, dni, telefono, direccion, correo);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    @Override
    public String toString() {
        return "Cliente: " + getNombre() + " " + getApellido() +
               " | DNI: " + getDni() +
               " | Tel: " + getTelefono() +
               " | Direccion: " + getDireccion() +
               " | Correo: " + correo;
    }
}


