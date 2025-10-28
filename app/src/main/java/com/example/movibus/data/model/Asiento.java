package com.example.movibus.data.model;

public class Asiento {

    // Enum para los estados posibles de un asiento
    public enum Estado {
        DISPONIBLE,
        OCUPADO,
        SELECCIONADO,
        PASILLO // Para representar espacios vacíos
    }

    private String numero;
    private int piso;
    private Estado estado;

    public Asiento(String numero, int piso, Estado estado) {
        this.numero = numero;
        this.piso = piso;
        this.estado = estado;
    }

    // Getters y Setters
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public int getPiso() { return piso; }
    public void setPiso(int piso) { this.piso = piso; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
}