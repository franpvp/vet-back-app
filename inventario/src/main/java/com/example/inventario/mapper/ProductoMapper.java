package com.example.inventario.mapper;

import com.example.inventario.dto.ProductoDto;
import com.example.inventario.persistence.entity.ProductoEntity;

public class ProductoMapper {

    public static ProductoEntity productoDtoToEntity(ProductoDto productoDto) {
        return ProductoEntity.builder()
                .nombre(productoDto.getNombre())
                .descripcion(productoDto.getDescripcion())
                .precio(productoDto.getPrecio())
                .proveedor(productoDto.getProveedor())
                .build();
    }

    public static ProductoDto productoEntityToDto(ProductoEntity productoEntity) {
        return ProductoDto.builder()
                .nombre(productoEntity.getNombre())
                .descripcion(productoEntity.getDescripcion())
                .precio(productoEntity.getPrecio())
                .proveedor(productoEntity.getProveedor())
                .build();
    }
}
