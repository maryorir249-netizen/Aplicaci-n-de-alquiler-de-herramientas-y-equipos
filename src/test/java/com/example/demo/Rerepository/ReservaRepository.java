package com.example.demo.Rerepository;
/** 
 * Repositorio para la  entidad Alquiler.
 */

import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends jpaRepository<Alquiler,long> {

    //Ejemplo de busqueda: Alquieres pendientes de debolucion (fecha fin pasada y estado "ALQUILA")
    List<Alquiler>findBychaFinBeforeAndEstado(localData fechalimite, String estado);
} {

}