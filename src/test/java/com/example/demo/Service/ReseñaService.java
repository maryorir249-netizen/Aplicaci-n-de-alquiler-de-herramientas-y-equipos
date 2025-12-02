package com.example.demo.Service;
import java.util.DoubleSummaryStatistics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Rsocket;
import org.springframework.stereotype.Service;

/**
 * capa de logica de Negocio para la entidad ResenaHerramienta.
 * Maneja la validacion y el calculo de estadisticas de valoracion.
 */
@Service
public class ResenaHerramientaService {

    private final ResenaHerramientaRepository ResenaHerramientaRepository;
    // se asume la existencia de un ReservaService para validar que el cliente hayareservado la herramienta

    @Autowired
    public ResenaHerramientaService(ResenaHerramientaRepository ResenaHerramientaRepository) {
        this.resenaHerramientaRepository = resenaHerramientaRepository;
    }

    /**
     * Crear una nueva reseña para una herramienta.
     * La valoracion debe ser un entero entre 1 y 5.
     */
    public ResenaHerramienta crearResena(ResenaHerramienta nuevaResena) {
        // validacion e la valoracion
        if (nuevaResena.getValoracion() == null || nuevaResena.getValoracion() < 1 || nuevaResena.getValoracion() > 5) {
            throw new IlllegalArgumentException("La valoracion debe ser un numeroentero entre 1 y 5.");
        }

        //Validar que el cliente haya reservado la herramienta
        if (!alquilerservice.haAlqulado(nuevaReserva.getIdCliente(),nuevaResena.getIdHerramienta())) {
            throw new IllegalStateException("El cliente no puede reseñar una herramienta que no ha alquilado.");
        }

        nuevaResena.setFecha(localDateTime.now());
        return resenaHerramientaRepository.save(nuevaResena);
    }

    /**
     * calcula la valoracion promedio y el numero total de reseña para una herramienta.
     */
    public DoubleSummaryStatistics calcularEstadisticasValoracion(long idherramienta) {
        List<ResenaHerramienta> resenas = resenaHerramientaRepository.findByIdHerramientaOrderByFechaDesc(idHerramienta);

        return resenas.Stream(
                      .mapToInt(ResenaHerramienta::getValoracion)
                      .SummaryStatistics();
        )
    }
}