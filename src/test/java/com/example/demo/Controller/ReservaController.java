package com.example.demo.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import oreg.springframework.http.httpStatus;
import org.springframework.web.bind.annotation.*;


/** 
 * controlador REST para la gestion de ALquileres de Herramientas.
*/ 
@RestController 
@RequestMapping("/api/alquileres")
public class reservaController{
       
         private final reservarService reservaService;

         @Autowired
         public reservaController(reservarService) {
            this.reservaService = resrvaSerivice;
         }

         // Endpoint: POST /api/alquilers
         @POSTMapping
         public ResponseEntity<Alquiler> registrarAlquiler(@RequetBody Alquiler nuevoAlquiler) {
            try {
                // Llama a la logica de negocio parab registrar y validar la disponibilidad
                Alquiler alquilerRegistrado = alquilerService.registrara.Alquiler(nuevoAlquiler);
                return new ResponseEntity<>(alquilerResgistrado, httpStatus.CREATED);

            } catch (IllegalStateException e) {
                // Manejo de errores de negocio, como herramientas no disponible
                return new ResponseEntity<>(null, httpStatus.BAD_REQUEST9);

            }
         }
} 
