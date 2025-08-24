package com.example.inventario.dto;

import com.example.inventario.persistence.entity.ProductoEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InventarioDto {

    private Long id;
    private ProductoEntity productoEntity;
    private Integer stock;
}
