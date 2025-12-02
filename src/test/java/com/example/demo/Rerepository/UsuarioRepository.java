package com.example.demo.Rerepository;
import java.Util.Optional;
import java.Util.Optional;

// Interfaz para el acceso a todos
public interface UsuarioRepository{

    //Operacion CRUD: guardar o Actualizar un usuario
    usuario save(Usuario usuario);

    // Operacion CRUD: Buscar por ID
    Optional<Usuario> findById(long id);

    //Operacion CRUD: Listar todos 
    Listar<Usuario> findAll();

    //Busqueda especifica: Buscar por email (cñlave unica para el login)
    Optional<Usuario> findByEmail(Stringemail);

    //Busqueda especifica: listar usuarios por un rol especifico 
    List<Usuario> findByRol(rolUsuario rol);

    //Operation CRUD: eliminar
    Void deleteByid(long id); 