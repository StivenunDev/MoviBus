package com.example.movibus.data.model;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Persona implements Parcelable {

    // CAMPOS DB (tabla 'personas')
    private long id_persona;
    private String nombre;
    private String apellido;
    private String tipo_documento;
    private String numero_documento;
    private LocalDate fecha_nacimiento;
    private String celular;
    private String email;
    private Integer direccion;

    // Constructor de registro de pasajero (usado para la recolección de datos)
    public Persona(String nombre, String apellido, String tipo_documento, String numero_documento, LocalDate fecha_nacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipo_documento = tipo_documento;
        this.numero_documento = numero_documento;
        this.fecha_nacimiento = fecha_nacimiento;
    }

    // constructor completo
    public Persona(long id_persona, String nombre, String apellido, String tipo_documento, String numero_documento, LocalDate fecha_nacimiento, String celular, String email, Integer direccion) {
        this.id_persona = id_persona;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipo_documento = tipo_documento;
        this.numero_documento = numero_documento;
        this.fecha_nacimiento = fecha_nacimiento;
        this.celular = celular;
        this.email = email;
        this.direccion = direccion;
    }

    // Getters y Setters...

    public long getId_persona() {
        return id_persona;
    }

    public void setId_persona(long id_persona) {
        this.id_persona = id_persona;
    }

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {this.nombre = nombre;}

    public String getApellido() {return apellido;}

    public void setApellido(String apellido) {this.apellido = apellido;    }

    public String getTipo_documento() {return tipo_documento;    }

    public void setTipo_documento(String tipo_documento) {this.tipo_documento = tipo_documento;    }

    public String getNumero_documento() {return numero_documento;    }

    public void setNumero_documento(String numero_documento) {this.numero_documento = numero_documento;    }

    public LocalDate getFecha_nacimiento() {return fecha_nacimiento;    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {this.fecha_nacimiento = fecha_nacimiento;    }

    public String getCelular() {return celular;    }

    public void setCelular(String celular) {this.celular = celular;    }

    public String getEmail() {return email;    }

    public void setEmail(String email) {this.email = email;    }

    public Integer getDireccion() {return direccion;    }

    public void setDireccion(Integer direccion) {this.direccion = direccion;    }

    // IMPLEMENTACIÓN PARCELABLE


    protected Persona(Parcel in) {
        id_persona = in.readLong();
        nombre = in.readString();
        apellido = in.readString();
        tipo_documento = in.readString();
        numero_documento = in.readString();

        String fechaStr = in.readString();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && fechaStr != null) {
            fecha_nacimiento = LocalDate.parse(fechaStr);
        } else {
            fecha_nacimiento = null;
        }

        celular = in.readString();
        email = in.readString();

        int dir = in.readInt();
        direccion = (dir != -1) ? dir : null;
    }


    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(id_persona);
        dest.writeString(nombre);
        dest.writeString(apellido);
        dest.writeString(tipo_documento);
        dest.writeString(numero_documento);

        // GUARDAR COMO STRING (ISO: 2025-04-05T10:30:00)
        dest.writeString(fecha_nacimiento != null ? fecha_nacimiento.toString() : null);

        dest.writeString(celular);
        dest.writeString(email);
        dest.writeInt(direccion != null ? direccion : -1);
    }
    @Override
    public int describeContents() { return 0; }
    public static final Creator<Persona> CREATOR = new Creator<Persona>() {
        @Override public Persona createFromParcel(Parcel in) { return new Persona(in); }
        @Override public Persona[] newArray(int size) { return new Persona[size]; }
    };
}