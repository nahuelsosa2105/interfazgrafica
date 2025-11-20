package com.veterinaria;

import java.time.LocalDate;

public class Cita {
    private Integer id;
    private LocalDate fecha;
    private Especialidad especialidad;
    private Cliente cliente;
    private Veterinario veterinario;
    private String motivo;

    public Cita(Integer id, LocalDate fecha, Especialidad especialidad, Cliente cliente, Veterinario veterinario, String motivo) {
        this.id = id;
        this.fecha = fecha;
        this.especialidad = especialidad;
        this.cliente = cliente;
        this.veterinario = veterinario;
        this.motivo = motivo;
    }

    public Cita(LocalDate fecha, Especialidad especialidad, Cliente cliente, Veterinario veterinario, String motivo) {
        this(null, fecha, especialidad, cliente, veterinario, motivo);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public Especialidad getEspecialidad() { return especialidad; }
    public Cliente getCliente() { return cliente; }
    public Veterinario getVeterinario() { return veterinario; }
    public String getMotivo() { return motivo; }

    @Override
    public String toString() {
        return "Cita {" + fecha +
                ", " + especialidad +
                ", Cliente=" + cliente.getApellido() + " " + cliente.getNombre() +
                ", Vet=" + veterinario.getApellido() + " " + veterinario.getNombre() +
                ", Motivo='" + motivo + "'}";
    }
}


