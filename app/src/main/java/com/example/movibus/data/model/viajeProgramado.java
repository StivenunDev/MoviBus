package com.example.movibus.data.model; // O el nombre de tu paquete

public class viajeProgramado {

    private String horaSalida;
    private String terminalSalida;
    private String horaLlegada;
    private String terminalLlegada;
    private int asientosDisponibles;
    private String duracionViaje;
    private double precio;
    private String servicio; // Ej: "160°"

    // Constructor
    public viajeProgramado(String horaSalida, String terminalSalida, String horaLlegada, String terminalLlegada, int asientosDisponibles, String duracionViaje, double precio, String servicio) {
        this.horaSalida = horaSalida;
        this.terminalSalida = terminalSalida;
        this.horaLlegada = horaLlegada;
        this.terminalLlegada = terminalLlegada;
        this.asientosDisponibles = asientosDisponibles;
        this.duracionViaje = duracionViaje;
        this.precio = precio;
        this.servicio = servicio;
    }

    // Getters
    public String getHoraSalida() { return horaSalida; }
    public String getTerminalSalida() { return terminalSalida; }
    public String getHoraLlegada() { return horaLlegada; }
    public String getTerminalLlegada() { return terminalLlegada; }
    public int getAsientosDisponibles() { return asientosDisponibles; }
    public String getDuracionViaje() { return duracionViaje; }
    public double getPrecio() { return precio; }
    public String getServicio() { return servicio; }
}