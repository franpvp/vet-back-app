package com.example.inventario.service;

import com.example.inventario.dto.ProductoDto;

import java.util.List;

public interface ProductoService {

    List<ProductoDto> obtenerProductos();
    ProductoDto obtenerProducto(Long id);
    ProductoDto crearProducto(ProductoDto productoDto);
    ProductoDto modifcarProducto(ProductoDto productoDto, Long id);
    void eliminarProducto(Long id);

}
