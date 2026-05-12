package com.example.ComercioAPP.servicios;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ComercioAPP.modelos.Usuario;
import com.example.ComercioAPP.repositorios.IUsuarioRepositorio;

@Service
public class UsuarioServicio {

    @Autowired
    private IUsuarioRepositorio repositorio;

    public Usuario guardUsuario(Usuario datosUsuario) {
        return repositorio.save(datosUsuario);
    }

    public List<Usuario> listarUsuarios(){
        return repositorio.findAll();
    }

    public Optional<Usuario> buscarID(UUID id){
        return repositorio.findById(id);
    }

}
