
package com.example.demo.model;

public class Reserva {
    private long id_usuario;
    private long id_herramienta;
    private String fechaInicio;
    private String fechaFin;
    private String opcionesPago;
    private String estadoReserva;
    private String entregaDomicilio; 


    public Reserva() {
    }

    public Reserva(long id, long id_usuario, long id_herramienta, String fechaInicio, String fechaFin, String opcionesPago, String estadoReserva, String entregaDomicilio) {
        this.id_usuario = id_usuario;
        this.id_herramienta = id_herramienta;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.opcionesPago = opcionesPago;
        this.estadoReserva = estadoReserva;
        this.entregaDomicilio = entregaDomicilio;
    }

   
    public long getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(long id_usuario) {
        this.id_usuario = id_usuario;
    }

    public long getId_herramienta() {
        return id_herramienta;
    }

    public void setId_herramienta(long id_herramienta) {
        this.id_herramienta = id_herramienta;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getOpcionesPago() {
        return opcionesPago;
    }

    public void setOpcionesPago(String opcionesPago) {
        this.opcionesPago = opcionesPago;
    }

    public String getEstadoReserva() {
        return estadoReserva;
    }

    public void setEstadoReserva(String estadoReserva) {
        this.estadoReserva = estadoReserva;
    }

    public String getEntregaDomicilio() {
        return entregaDomicilio;
    }

    public void setEntregaDomicilio(String entregaDomicilio) {
        this.entregaDomicilio = entregaDomicilio;
    }
}


