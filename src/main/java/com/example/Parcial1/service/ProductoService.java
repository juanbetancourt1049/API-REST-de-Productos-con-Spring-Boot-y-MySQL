package com.example.Parcial1.service;

import java.util.List;
import java.util.Optional;

import com.example.Parcial1.model.Producto;

public interface ProductoService {
    Producto guardarProducto(Producto producto);
    List<Producto> obtenerTodosLosProductos();
    Optional<Producto> obtenerProductoPorId(Long id);
    Producto actualizarProducto(Long id, Producto producto);
    void eliminarProducto(Long id);
}