package com.example.ComercioAPP.repositorios;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ComercioAPP.modelos.Usuario;

public interface IUsuarioRepositorio extends JpaRepository<Usuario,UUID> {

    //personalizando busquedas en la tabla USUARIO
    
    //Bucando por nombres
    List<Usuario> findByNombres(String nombres);
    //Buscando por Correo
    Optional<Usuario> findByCorreo(String correo);

}
