package com.example.inventario.service.impl;

import com.example.inventario.dto.ProductoDto;
import com.example.inventario.mapper.ProductoMapper;
import com.example.inventario.persistence.entity.ProductoEntity;
import com.example.inventario.persistence.repository.ProductoRepository;
import com.example.inventario.service.ProductoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<ProductoDto> obtenerProductos(){
        List<ProductoEntity> listaProducto = productoRepository.findAll();
        if (listaProducto.isEmpty()){
            return null;
        }

        return listaProducto.stream()
                .map(productoEntity -> ProductoMapper.productoEntityToDto(productoEntity))
                .toList();

    }

    @Override
    public ProductoDto obtenerProducto(Long id) {
        Optional<ProductoEntity> productoEntity = productoRepository.findById(id);
        if (!productoEntity.isPresent()){
            log.info("No se ha encontrado el producto con id [{}]", productoEntity.get().getId());
        }

        return ProductoMapper.productoEntityToDto(productoEntity.get());
    }

    @Override
    public ProductoDto crearProducto(ProductoDto productoDto) {
        ProductoEntity productoEntity = ProductoEntity.builder()
                .nombre(productoDto.getNombre())
                .descripcion(productoDto.getDescripcion())
                .precio(productoDto.getPrecio())
                .proveedor(productoDto.getProveedor())
                .build();

        productoRepository.save(productoEntity);
        return null;
    }

    @Override
    public ProductoDto modifcarProducto(ProductoDto productoDto, Long id) {
        Optional<ProductoEntity> productoEntity = productoRepository.findById(id);
        if (!productoEntity.isPresent()){
            log.error("Producto no encontrado con id [{}]", id);
            return null;
        }
        ProductoEntity productoEntityModificado = productoEntity.get().toBuilder()
                .nombre(productoDto.getNombre())
                .descripcion(productoDto.getDescripcion())
                .precio(productoDto.getPrecio())
                .proveedor(productoDto.getProveedor())
                .build();

        return ProductoMapper.productoEntityToDto(productoEntityModificado);
    }

    @Override
    public void eliminarProducto(Long id) {
        Optional<ProductoEntity> productoEntity = productoRepository.findById(id);
        if (!productoEntity.isPresent()){
            return;
        }

        productoRepository.deleteById(id);

    }
}
