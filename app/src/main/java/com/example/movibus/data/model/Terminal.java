package com.example.movibus.data.model;

import androidx.annotation.NonNull;

public class Terminal {

    private int id_terminal;
    private  String nombre;

    public Terminal (int id_terminal, String nombre){
        this.id_terminal = id_terminal;
        this.nombre= nombre;
    }
    public int getId_terminal() {
        return id_terminal;
    }

    public void setId_terminal(int id_terminal) {
        this.id_terminal = id_terminal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @NonNull
    @Override
    public String toString() {
        return "Terminal{" +
                "id_terminal=" + id_terminal +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
