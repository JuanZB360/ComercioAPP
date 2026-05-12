package com.example.ComercioAPP.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ComercioAPP.repositorios.IProductosRepositorio;

@Service
public class ProductoServicio {

    @Autowired
    private IProductosRepositorio repositorio;

    
}
