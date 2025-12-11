package com.example.movibus.data.model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.util.Date;

public class Asiento implements Parcelable {

    // Enumeración para el estado de la UI
    public enum Estado {
        DISPONIBLE, OCUPADO, SELECCIONADO, PASILLO
    }

    // CAMPOS DE LA BASE DE DATOS

    private long id_asiento;         // PK de 'asientos'
    private int id_bus;              // FK a 'buses'
    private String numero_asiento;   // número o código visible del asiento
    private int piso;                // piso del bus (1 o 2)
    private String ubicacion;        // VENTANA, PASILLO, MEDIO
    private int id_tipo_asiento;     // FK a 'tipos_asiento'
    private Date fecha_creacion;     // fecha de registro en la BD

    //  CAMPOS DE LA APLICACIÓN / UI
    private Estado estado;           // Estado actual del asiento en la UI


    // CONSTRUCTORES


    // Constructor simple (usado para generar el mapa de asientos en la UI)
    public Asiento(String numero_asiento, int piso, Estado estado) {
        this.numero_asiento = numero_asiento;
        this.piso = piso;
        this.estado = estado;
    }

    // Constructor completo (usado al recuperar de la API/BD)
    public Asiento(long id_asiento, int id_bus, String numero_asiento, int piso,
                   String ubicacion, int id_tipo_asiento, Date fecha_creacion, Estado estado) {
        this.id_asiento = id_asiento;
        this.id_bus = id_bus;
        this.numero_asiento = numero_asiento;
        this.piso = piso;
        this.ubicacion = ubicacion;
        this.id_tipo_asiento = id_tipo_asiento;
        this.fecha_creacion = fecha_creacion;
        this.estado = estado;
    }
    protected Asiento(@NonNull Parcel in) {
        id_asiento = in.readLong();
        id_bus = in.readInt();
        numero_asiento = in.readString();
        piso = in.readInt();
        ubicacion = in.readString();
        id_tipo_asiento = in.readInt();

        long tmpFechaCreacion = in.readLong();
        fecha_creacion = tmpFechaCreacion == -1L ? null : new Date(tmpFechaCreacion);

        // Leer enum por nombre (maneja nulls)
        String estadoName = in.readString();
        estado = estadoName == null ? null : Estado.valueOf(estadoName);
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(id_asiento);
        dest.writeInt(id_bus);
        dest.writeString(numero_asiento);
        dest.writeInt(piso);
        dest.writeString(ubicacion);
        dest.writeInt(id_tipo_asiento);

        dest.writeLong(fecha_creacion != null ? fecha_creacion.getTime() : -1L);

        // Escribir enum por nombre; si es null, escribir null
        dest.writeString(estado != null ? estado.name() : null);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Asiento> CREATOR = new Creator<Asiento>() {
        @Override
        public Asiento createFromParcel(Parcel in) {
            return new Asiento(in);
        }

        @Override
        public Asiento[] newArray(int size) {
            return new Asiento[size];
        }
    };



    // 🔍 GETTERS Y SETTERS

    public long getId_asiento() { return id_asiento; }
    public void setId_asiento(long id_asiento) { this.id_asiento = id_asiento; }
    public int getId_bus() { return id_bus; }
    public void setId_bus(int id_bus) { this.id_bus = id_bus; }
    public String getNumero_asiento() { return numero_asiento; }
    public void setNumero_asiento(String numero_asiento) { this.numero_asiento = numero_asiento; }
    public int getPiso() { return piso; }
    public void setPiso(int piso) { this.piso = piso; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public int getId_tipo_asiento() { return id_tipo_asiento; }
    public void setId_tipo_asiento(int id_tipo_asiento) { this.id_tipo_asiento = id_tipo_asiento; }
    public Date getFecha_creacion() { return fecha_creacion; }
    public void setFecha_creacion(Date fecha_creacion) { this.fecha_creacion = fecha_creacion; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }



    // 🧩 MÉTODOS AUXILIARES (opcional)

    @Override
    public String toString() {
        return "Asiento{" +
                "id_asiento=" + id_asiento +
                ", id_bus=" + id_bus +
                ", numero_asiento='" + numero_asiento + '\'' +
                ", piso=" + piso +
                ", ubicacion='" + ubicacion + '\'' +
                ", id_tipo_asiento=" + id_tipo_asiento +
                ", fecha_creacion=" + fecha_creacion +
                ", estado=" + estado +
                '}';
    }
}
