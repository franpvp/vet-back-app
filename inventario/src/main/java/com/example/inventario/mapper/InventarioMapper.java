package com.example.inventario.mapper;

import com.example.inventario.dto.InventarioDto;
import com.example.inventario.persistence.entity.InventarioEntity;

public class InventarioMapper {

    public static InventarioEntity inventarioDtoToEntity(InventarioDto inventarioDto) {
        return InventarioEntity.builder()
                .productoEntity(inventarioDto.getProductoEntity())
                .stock(inventarioDto.getStock())
                .build();
    }

    public static InventarioDto inventarioEntityToDto(InventarioEntity inventarioEntity) {
        return InventarioDto.builder()
                .productoEntity(inventarioEntity.getProductoEntity())
                .stock(inventarioEntity.getStock())
                .build();
    }
}
