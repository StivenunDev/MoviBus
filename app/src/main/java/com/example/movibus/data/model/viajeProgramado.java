package com.example.movibus.data.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.Date;

public class viajeProgramado implements Parcelable  {

    // 🗄️ CAMPOS DE LA BASE DE DATOS

    private long id_viaje_programado;     // PK de 'viajes_programados'
    private int id_ruta;                  // FK a 'rutas'
    private int id_bus;                   // FK a 'buses'
    private int id_conductor;             // FK a 'conductores'
    private Date fecha_hora_salida;       // fecha y hora de salida
    private Date fecha_hora_llegada_estimada; // fecha y hora estimada de llegada
    private double precio_base_asiento;   // precio base del pasaje
    private String estado;                // ACTIVO, CANCELADO, FINALIZADO, etc.
    private Date fecha_creacion;          // fecha de registro
    private Date fecha_actualizacion;     // última modificación


    // CAMPOS DE LA APLICACIÓN / UI (opcionales)

    // Estos pueden servir para mostrar datos derivados o enriquecidos en la UI
    private String nombreRuta;            // nombre de la ruta (opcional, para mostrar en UI)
    private String nombreConductor;       // nombre del conductor (opcional, para UI)
    private String placaBus;              // placa o código del bus (opcional)


    // CONSTRUCTORES


    // Constructor vacío
    public viajeProgramado() {}

    // Constructor completo (usado al recuperar desde la BD o API)
    public viajeProgramado(long id_viaje_programado, int id_ruta, int id_bus, int id_conductor,
                           Date fecha_hora_salida, Date fecha_hora_llegada_estimada,
                           double precio_base_asiento, String estado,
                           Date fecha_creacion, Date fecha_actualizacion) {
        this.id_viaje_programado = id_viaje_programado;
        this.id_ruta = id_ruta;
        this.id_bus = id_bus;
        this.id_conductor = id_conductor;
        this.fecha_hora_salida = fecha_hora_salida;
        this.fecha_hora_llegada_estimada = fecha_hora_llegada_estimada;
        this.precio_base_asiento = precio_base_asiento;
        this.estado = estado;
        this.fecha_creacion = fecha_creacion;
        this.fecha_actualizacion = fecha_actualizacion;
    }

    // IMPLEMENTACIÓN DE PARCELABLE


    protected viajeProgramado(Parcel in) {
        id_viaje_programado = in.readLong();
        id_ruta = in.readInt();
        id_bus = in.readInt();
        id_conductor = in.readInt();
        precio_base_asiento = in.readDouble();
        estado = in.readString();
        nombreRuta = in.readString();
        nombreConductor = in.readString();
        placaBus = in.readString();

        // Fechas como long (milisegundos)
        long salida = in.readLong();
        fecha_hora_salida = salida == -1 ? null : new Date(salida);

        long llegada = in.readLong();
        fecha_hora_llegada_estimada = llegada == -1 ? null : new Date(llegada);

        long creacion = in.readLong();
        fecha_creacion = creacion == -1 ? null : new Date(creacion);

        long actualizacion = in.readLong();
        fecha_actualizacion = actualizacion == -1 ? null : new Date(actualizacion);
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(id_viaje_programado);
        dest.writeInt(id_ruta);
        dest.writeInt(id_bus);
        dest.writeInt(id_conductor);
        dest.writeDouble(precio_base_asiento);
        dest.writeString(estado);
        dest.writeString(nombreRuta);
        dest.writeString(nombreConductor);
        dest.writeString(placaBus);

        // Guardar fechas como long (para evitar NullPointerException)
        dest.writeLong(fecha_hora_salida != null ? fecha_hora_salida.getTime() : -1);
        dest.writeLong(fecha_hora_llegada_estimada != null ? fecha_hora_llegada_estimada.getTime() : -1);
        dest.writeLong(fecha_creacion != null ? fecha_creacion.getTime() : -1);
        dest.writeLong(fecha_actualizacion != null ? fecha_actualizacion.getTime() : -1);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<viajeProgramado> CREATOR = new Creator<viajeProgramado>() {
        @Override
        public viajeProgramado createFromParcel(Parcel in) {
            return new viajeProgramado(in);
        }

        @Override
        public viajeProgramado[] newArray(int size) {
            return new viajeProgramado[size];
        }
    };

    // GETTERS Y SETTERS

    public long getId_viaje_programado() { return id_viaje_programado; }
    public void setId_viaje_programado(long id_viaje_programado) { this.id_viaje_programado = id_viaje_programado; }
    public int getId_ruta() { return id_ruta; }
    public void setId_ruta(int id_ruta) { this.id_ruta = id_ruta; }
    public int getId_bus() { return id_bus; }
    public void setId_bus(int id_bus) { this.id_bus = id_bus; }
    public int getId_conductor() { return id_conductor; }
    public void setId_conductor(int id_conductor) { this.id_conductor = id_conductor; }
    public Date getFecha_hora_salida() { return fecha_hora_salida; }
    public void setFecha_hora_salida(Date fecha_hora_salida) { this.fecha_hora_salida = fecha_hora_salida; }
    public Date getFecha_hora_llegada_estimada() { return fecha_hora_llegada_estimada; }
    public void setFecha_hora_llegada_estimada(Date fecha_hora_llegada_estimada) { this.fecha_hora_llegada_estimada = fecha_hora_llegada_estimada; }
    public double getPrecio_base_asiento() { return precio_base_asiento; }
    public void setPrecio_base_asiento(double precio_base_asiento) { this.precio_base_asiento = precio_base_asiento; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Date getFecha_creacion() { return fecha_creacion; }
    public void setFecha_creacion(Date fecha_creacion) { this.fecha_creacion = fecha_creacion; }
    public Date getFecha_actualizacion() { return fecha_actualizacion; }
    public void setFecha_actualizacion(Date fecha_actualizacion) { this.fecha_actualizacion = fecha_actualizacion; }



    public String getNombreRuta() { return nombreRuta; }
    public void setNombreRuta(String nombreRuta) { this.nombreRuta = nombreRuta; }
    public String getNombreConductor() { return nombreConductor; }
    public void setNombreConductor(String nombreConductor) { this.nombreConductor = nombreConductor; }
    public String getPlacaBus() { return placaBus; }
    public void setPlacaBus(String placaBus) { this.placaBus = placaBus; }


    // MÉTODOS AUXILIARES

    @Override
    public String toString() {
        return "ViajeProgramado{" +
                "id_viaje_programado=" + id_viaje_programado +
                ", id_ruta=" + id_ruta +
                ", id_bus=" + id_bus +
                ", id_conductor=" + id_conductor +
                ", fecha_hora_salida=" + fecha_hora_salida +
                ", fecha_hora_llegada_estimada=" + fecha_hora_llegada_estimada +
                ", precio_base_asiento=" + precio_base_asiento +
                ", estado='" + estado + '\'' +
                ", fecha_creacion=" + fecha_creacion +
                ", fecha_actualizacion=" + fecha_actualizacion +
                '}';
    }




}
