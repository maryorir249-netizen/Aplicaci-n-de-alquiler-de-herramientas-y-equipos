
package com.example.demo.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/alquileres")
public class HerramientaController {

    private final HerramientaService herramientaService;

    @Autowired
    public HerramientaController(HerramientaService HerramientaService) {
        this.HerramientaService = HerramientaService;
    }

    // Enpoint: POST/ api/herramuientas - crear o actualizar herramienta
    @PostMapping
    public ResponseEntity<Herramkenta> guardarHerramientas(@RequestBody Herramienta herramienta){
        try {
            Herramienta herramientaGuardada = herramientaService.guardarHerramienta(herramienta);
            return new ResponseEntity<>(herramientaGuardada, HttpStatus.CREATED);
        } catch (IlegalAergumentException e){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    // Endpoint: GET/api/herramientas/disponibles - esto lo podrá ver el público
    @GetMapping("/disponibles")
    public ResponseEntity<List<Herramienta>> obtenerHerramientasDisponibles() {
        List<Herramienta> herramientas = herramientaService.obtenerHerramientasDisponibles();
        return ResponseEntity.ok(herramientas);
    }

    // Tranferencia de datos DTO para actualizar solo el estado
    static class EstadoRequest {
        public EstadoHerramienta estado;

      
    }
     
    // Endpoint: PATCH /api/herramientas/{id}/estado - actualizacion de estado por administrador del sistema
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Herramienta> actualizarEstadoHerramienta(@PathVariable Long id, @RequestBody EstadoRequest request) {
        try {
            Herramienta herramientaActualizada = herramientaService.actualizarEstado(id, request.estado);
            return ResponseEntity.ok(herramientaActualizada);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        }

        }
}