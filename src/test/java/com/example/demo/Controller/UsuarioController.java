package com.example.demo.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.Util.list;
import java.Util.NoSuchElementException;

/**
 * Controlador REST para la gestion de Usuarios (Clientes y proveedores).
 */
@RestController
@RequestMapping
public class UsuarioController {

    private final Usuarioservice UsuarioService;

    @Autowired
    public UsuarioController(Usuarioservice Usuarioservice) {
        this.UsuarioService = UsuarioService;

    }

    // Endpoint: POST /api/usuarios/registrar

    @PostMapping("/registrar")
    public ResponseEntity<usuario>registrarusuario(@RequestBody Usuario usuario) {
        try {
            // Llama a la logica de negocio (service)
            Usuario usuarioCreado = UsuarioService.registrarNuevoUsuario(usuario);
                return new ResponseEntity<>(usuarioCreado,HttpStatus.CREATED);

            }catch (IllegalStateException e) {
                //409 confict por Email duplicado
                return new ResponseEntity<>(null,HttpStatus.CONFLICT);
            } catch (Exception e) {
                //400 Bad Request por otros errores de validacion
                return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
            }

        }

        // Endpoint: GET /api/usuarios/{id}
        @GetMapping("{id}")
        public ResponseEntity<Usuario>obtenerUsuarioporId(@PathVariable long id) {
            try {
                usuario usuario = Usuarioservice.buscarUsuarioporId(id);
                return new ResponseEntity<>(null,HttpStatus.CONFLICT);
            } catch (NoSuchElementException e) {
                // 404 Not found
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }

            }

            // Endpoint:GET /api/usuarios/proveedores
            @GetMapping("/proveedores")
            public ResponseEntity<list<Usuario>> obtenerListaProveedor() {
                // Llama a la logica de negocio service para obtener solo  los proveedores
                list<Usuario> proveedores = UsuarioService.obtenerproveedores();
                return ResponseEntity.ok(proveedores);
            }
            // Endpoint: GET /api/usuarios/{id} es proveedores
            @GetMapping("/{id}es_proveedor")
            public ResponseEntity<Boolean>verificarRolproveedor(@PathVariable long id) {
                try {
                    boolean esProveedor = UsuarioService.esProveedor (id);
                    return ResponseEntity.ok(esProveedor);
                } catch (Exception e) {
                    // Maneja si el ID no existe