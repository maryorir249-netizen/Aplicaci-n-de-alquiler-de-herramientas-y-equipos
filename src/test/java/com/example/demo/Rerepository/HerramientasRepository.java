package com.example.demo.Rerepository;
public interface HerramientasRepository{
Herramienta save (Herramienta Herramienta);Optional<Herramienta> findById(long id);

// busqueda por estdo
List<Herramienta> findByEstado(EstadoHerramienta estdo);

// Busqueda por nombre o descripcion de para la busqueda que realice el cliente 
Lista<Herramienta> findByNobreContainingIgnoreCaseOrDescripcionContainingIgnoreCase(String nombre, String descripcion)

}