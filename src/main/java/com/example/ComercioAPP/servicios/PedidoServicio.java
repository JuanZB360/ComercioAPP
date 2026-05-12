package com.example.ComercioAPP.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ComercioAPP.repositorios.IPedidoRepositorio;

@Service
public class PedidoServicio{

    @Autowired
    private IPedidoRepositorio repositorio;


}
