package com.example.demo.model;

public class Pago {
    private long id_reserva;
    private String opciponPagoEfectivo;
    private String opciponPagoLinea;
    private String monto;
    private String estadoPago;

    public Pago() {
    }

    public Pago(long id_reserva, String opciponPagoEfectivo, String opciponPagoLinea, String monto, String estadoPago){
    this.id_reserva = id_reserva;
    this.opciponPagoEfectivo = opciponPagoEfectivo;
    this.opciponPagoLinea = opciponPagoLinea;
    this.monto = monto;
    this.estadoPago = estadoPago;
    }

    public long getId_reserva() {
        return id_reserva;
    }

    public void setId_reserva(long id_reserva) {
        this.id_reserva = id_reserva;
    }

    public String getOpciponPagoEfectivo() {
        return opciponPagoEfectivo;
    }

    public void setOpciponPagoEfectivo(String opciponPagoEfectivo) {
        this.opciponPagoEfectivo = opciponPagoEfectivo;
    }

    public String getOpciponPagoLinea() {
        return opciponPagoLinea;
    }

    public void setOpciponPagoLinea(String opciponPagoLinea) {
        this.opciponPagoLinea = opciponPagoLinea;
    }

    public String getMonto() {
        return monto;
    }

    public void setMonto(String monto) {
        this.monto = monto;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

}