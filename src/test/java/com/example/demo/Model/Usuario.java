public package com.example.demo.model; { 

}



    public class usuario;
    private string nombre;
    private string correo;
    private string  direcciondeEntrega;
    private int id_reseña;

    public usuario(){

    }
    public usuario ( string nombre, string correo, string direcciondeEntrega, string historiaEntrega, int id_reseña)
    this.nombre = nombre;
    this. correo =  coreo;
    this. direccionEntrega = direccionEntrega;
    this. id_reseña = id_reseña;
    public usuario () {

    }
     public string getNombre() {
        return nombre;
     }   
     public void setNombre (){
        this.nombre = nombre;
     }
     public string getcorreo(){
        return correo;
     } 

     public void sectorcorreo( string correo) {
        this.correo = correo
     } 
     public string getDireccionEntrega( string direcciondeEntrega)  {
        this.direcciondeEntrega = direcciondeEntrega;
     }  
     public string getHistorialEntrega()   {
        return historiaEntrega;
    
     }   

     private void setHistorialEmtregastr(string historiaEntrega )   {
        this.historiaEntrega = historiaEntrega;
     }   

     public int getid_reseña ()  {
        return id_reseña;

     }  

     public void setId_reseña( int id_reseña ){
        this.id_reseña = id_reseña;
     }
                             
}
