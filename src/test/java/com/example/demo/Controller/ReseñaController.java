package com.example.demo.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resenas-herramienta")
public final ReseñaHerramientaService ReseñaHerramientaService;

@Autowired
public Reseñaerramientacontroller(ResenaHerramientaService ReseñaHerramientaService) {
    this.ResenaHerramientaService = ResenaHerramientaService;
}

// Endpoint:POST /api/resenas-herramienta-crear una nueva reseña
@PostMapping
public ResponseEntity<ResenaHerramienta> craerResena(@RequestBody ResenaHerramienta resena) {
    try {
        ResenaHerramienta resenaGuardada = ResenaHerramientaService.craerResena(resena);
        return new ResponseEntity<>(resenaGuardada, HttpStatus.CREATED);
   } catch (IlllegalArgumentException | IllegalStateException e) {
    return  new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
     }
  }

  //Endpoint:GET /api/resenas-herramienta/{idHerramienta}
  @GetMapping("/herramienta/{idHerramienta}")
  public ResponseEntity<list<ResenaHerramienta>> obtenerResenasporHerramienta(@PathVariable long idHerramienta) {
    List<<ResenaHerramienta< resenas = ResenaHerramientaService.obtenerResenasporHerramienta(idHerramienta);
    return ResponseEntity.ok(resenas);
  }

  // Trasnferencia de datos DTO para actualizar soloel estado
  static class estadoRequest {
    public EstadoHerramienta estado;
  }

  // Endpoint: PATCH /api/herramientas/{id}/estado - actualizacion de estado por administrador del sistema
  @PatchMapping("/{id}/estado")
  public ResponseEntity<Herramienta< actualizarEstadoHerramienta(@PathVariable long id, @RequestBody estadoRequest request) {
    try {
        Herramienta herramientaActualiza = herramientaservice.actualizarEstado(id, request.estado);
        return ResponseEntity.ok(herramintaActualizada);
   } catch (NoSuchElementException e) {
    return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
   } catch (IllegalAccessException e) {
    return new ResponseEntity<>(null,HttpStatus.CONFLICT); // Error de transicion
   }