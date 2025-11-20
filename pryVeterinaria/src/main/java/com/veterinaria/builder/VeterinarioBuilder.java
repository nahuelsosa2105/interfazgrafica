package com.veterinaria.builder;

import com.veterinaria.Veterinario;

public class VeterinarioBuilder {
    private String matricula;
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    private String direccion;

    public VeterinarioBuilder matricula(String matricula) {
        this.matricula = matricula;
        return this;
    }

    public VeterinarioBuilder nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public VeterinarioBuilder apellido(String apellido) {
        this.apellido = apellido;
        return this;
    }

    public VeterinarioBuilder dni(String dni) {
        this.dni = dni;
        return this;
    }

    public VeterinarioBuilder telefono(String telefono) {
        this.telefono = telefono;
        return this;
    }

    public VeterinarioBuilder direccion(String direccion) {
        this.direccion = direccion;
        return this;
    }

    public Veterinario build() {
        return new Veterinario(matricula, nombre, apellido, dni, telefono, direccion);
    }
}


