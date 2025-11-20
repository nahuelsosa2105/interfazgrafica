package com.veterinaria.builder;

import com.veterinaria.Cliente;

public class ClienteBuilder {
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    private String direccion;
    private String correo;

    public ClienteBuilder nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public ClienteBuilder apellido(String apellido) {
        this.apellido = apellido;
        return this;
    }

    public ClienteBuilder dni(String dni) {
        this.dni = dni;
        return this;
    }

    public ClienteBuilder telefono(String telefono) {
        this.telefono = telefono;
        return this;
    }

    public ClienteBuilder direccion(String direccion) {
        this.direccion = direccion;
        return this;
    }

    public ClienteBuilder correo(String correo) {
        this.correo = correo;
        return this;
    }

    public Cliente build() {
        return new Cliente(nombre, apellido, dni, telefono, direccion, correo);
    }
}


