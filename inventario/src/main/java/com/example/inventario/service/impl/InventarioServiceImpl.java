package com.example.inventario.service.impl;

import com.example.inventario.dto.InventarioDto;
import com.example.inventario.mapper.InventarioMapper;
import com.example.inventario.persistence.entity.InventarioEntity;
import com.example.inventario.persistence.repository.InventarioRepository;
import com.example.inventario.service.InventarioService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@Slf4j
public class InventarioServiceImpl implements InventarioService {

    private final InventarioRepository inventarioRepository;

    public InventarioServiceImpl(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }


    @Override
    public List<InventarioDto> obtenerInventario() {
        List<InventarioEntity> listaInventario = inventarioRepository.findAll();

        if (listaInventario.isEmpty()){
            log.info("No hay productos en el inventario");
            return Collections.emptyList();
        }

        return listaInventario.stream()
                .map(InventarioMapper::inventarioEntityToDto)
                .toList();
    }
}
