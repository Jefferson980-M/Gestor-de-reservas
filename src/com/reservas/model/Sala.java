package com.reservas.model;

public class Sala {
    private int idSala;
    private String nombre;
    private int capacidad;
    private boolean activa;

    public Sala(int idSala, String nombre, int capacidad, boolean activa) {
        this.idSala = idSala;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.activa = activa;
    }

    // Getters y Setters

    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    @Override
    public String toString() {
        return "Sala{" +
                "idSala=" + idSala +
                ", nombre='" + nombre + '\'' +
                ", capacidad=" + capacidad +
                ", activa=" + activa +
                '}';
    }
}
