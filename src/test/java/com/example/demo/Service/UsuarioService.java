package com.example.demo.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

/*
 * Capa de logíca de negocio para la entidad Usuario.
 * Contiene reglas para el registro y la consulta de usurios.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /*
     * Registra un nuevo usuario en el sistema.
     * El email debe ser único
     */
    public Usuario registrarNuevoUsuario(Usuario nuevoUsuario){
        if (usuarioRepository.findByEmail(nuevoUsuario.getEmail()).isPresent()) {
            //Lanza una excepción de negocio si email ya exixte
            throw new IllegalStateException("Email ya registrado");
        }
        // Asume que el rol se establece en el controlador o viene predefinido.
        return usuarioRepository.save(nuevoUsuario);
    
        }