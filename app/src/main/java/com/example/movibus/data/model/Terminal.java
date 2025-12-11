package com.example.movibus.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

public class Terminal implements Parcelable {

    // CAMPOS DE LA BASE DE DATOS
    private int id_terminal;     // PK de 'terminales'
    private String nombre;
    private int id_direccion;    // FK a 'direcciones'
    private String estado;       // ACTIVO, INACTIVO

    // Constructor UI (usado en la pantalla de inicio)
    public Terminal (int id_terminal, String nombre){
        this.id_terminal = id_terminal;
        this.nombre= nombre;
    }

    // Constructor completo
    public Terminal (int id_terminal, String nombre, int id_direccion, String estado){
        this.id_terminal = id_terminal;
        this.nombre= nombre;
        this.id_direccion = id_direccion;
        this.estado = estado;
    }

    // Getters y Setters...
    public int getId_terminal() { return id_terminal; }
    public void setId_terminal(int id_terminal) { this.id_terminal = id_terminal; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getId_direccion() { return id_direccion; }
    public void setId_direccion(int id_direccion) { this.id_direccion = id_direccion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    // MÉTODOS AUXILIARES
    @NonNull
    @Override
    public String toString() {
        return nombre;
    }
    // 📦 IMPLEMENTACIÓN DE PARCELABLE
    // =========================
    protected Terminal(Parcel in) {
        id_terminal = in.readInt();
        nombre = in.readString();
        id_direccion = in.readInt();
        estado = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id_terminal);
        dest.writeString(nombre);
        dest.writeInt(id_direccion);
        dest.writeString(estado);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Terminal> CREATOR = new Creator<Terminal>() {
        @Override
        public Terminal createFromParcel(Parcel in) {
            return new Terminal(in);
        }

        @Override
        public Terminal[] newArray(int size) {
            return new Terminal[size];
        }
    };
}