package com.veterinaria;

public class Veterinario extends Persona {
    private Integer id;
    private String matricula;

    public Veterinario(Integer id, String matricula, String nombre, String apellido, String dni, String telefono, String direccion) {
        super(nombre, apellido, dni, telefono, direccion);
        this.id = id;
        this.matricula = matricula;
    }

    public Veterinario(String matricula, String nombre, String apellido, String dni, String telefono, String direccion) {
        this(null, matricula, nombre, apellido, dni, telefono, direccion);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    @Override
    public String toString(){
        return "Veterinario: " + getNombre() + " " + getApellido() +
               " | DNI: " + getDni() +
               " | Matricula: " + matricula;
    }
}


