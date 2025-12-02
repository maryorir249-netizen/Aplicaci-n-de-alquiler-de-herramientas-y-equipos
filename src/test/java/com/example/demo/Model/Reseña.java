package com.example.demo.model;

public class Reseña {
    private long id_usuario;
    private long id_herramienta;
    private long id_proveedor;
    private double puntución;
    private String comentario;

    public Reseña() {
    }

    public Reseña(long id_usuario, long id_herramienta, long id_proveedor, double puntución, String comentario) {
        this.id_usuario = id_usuario;
        this.id_herramienta = id_herramienta;
        this.id_proveedor = id_proveedor;
        this.puntución = puntución;
        this.comentario = comentario;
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

    public long getId_proveedor() {
        return id_proveedor;
    }

    public void setId_proveedor(long id_proveedor) {
        this.id_proveedor = id_proveedor;
    }

    public double getPuntución() {
        return puntución;
    }

    public void setPuntución(double puntución) {
        this.puntución = puntución;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

}

