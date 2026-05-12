package com.example.ComercioAPP.repositorios;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ComercioAPP.modelos.Producto;

public interface IProductosRepositorio extends JpaRepository<Producto,UUID> {

}
