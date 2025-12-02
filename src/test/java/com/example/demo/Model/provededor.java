package com.example.demo.model;

public class provededor{

    private String nombre;
    private String informacionContacto;
    private String HerramientasOfrecidas;

    public provededor () {

    }
    public provededor ( String nombre, String infotmacionContacto, String HerramientasOfrecidas) {
        this.nombre = nombre;
        this.informacionContacto = informacionContacto;
        this.HerramientasOfrecidas = HerramientasOfrecidas;

    }
    public String getNombre (){
        return nombre;

    }


    
    public void setNombre( String nombre) {
         this.nombre = nombre;

    }


    public String getinformacionContacto() {
        return informacionContacto;

    }

    
    public void setinformacionContacto( String informacionContacto) {
        this.informacionContacto = informacionContacto;

    }
    public String getherramientasOfrecidas() {
        return HerramientasOfrecidas;
    
    }
    public void setHerramientasOfrecidas(String HerramientasOfrecidas) {
        this.HerramientasOfrecidas = HerramientasOfrecidas;
    }





    }

