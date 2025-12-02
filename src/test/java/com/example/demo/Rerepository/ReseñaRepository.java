package com.example.demo.Rerepository;
import java.util.List;
import java.util.Optional;

public interface ResenaHerramientaRepository {

    ResenaHerramienta save(ResenaHerramienta resena);

    Optional<ResenaHerramienta> findById(long id);
    
    // Para mostrar todas las reseñas de una herramienta en su página de dettale
    List<ResenaHerramientas> findByIdHerramientaOrderByFechaDesc(long idHerramienta);

    // Para evitar que un cliente  reseñe la misma herramienta múltiples veces tras un alquiler
    Optional<ResenaHerramienta> findByIdHerraientAndIdCliente(long idHerramienta, long idCliente);

}