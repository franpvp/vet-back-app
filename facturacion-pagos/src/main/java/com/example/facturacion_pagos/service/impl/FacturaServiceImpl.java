package com.example.facturacion_pagos.service.impl;

import com.example.facturacion_pagos.dto.FacturaDto;
import com.example.facturacion_pagos.mapper.FacturaMapper;
import com.example.facturacion_pagos.persistence.entity.FacturaEntity;
import com.example.facturacion_pagos.persistence.repository.FacturaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class FacturaServiceImpl implements FacturaService{

    private final FacturaRepository facturaRepository;

    public FacturaServiceImpl(FacturaRepository facturaRepository) {
        this.facturaRepository = facturaRepository;
    }

    @Override
    public List<FacturaDto> obtenerFacturas() {
        List<FacturaEntity> listaFacturas = facturaRepository.findAll();
        if (listaFacturas.isEmpty()){
            return null;
        }
        return listaFacturas.stream()
                .map(FacturaMapper::facturaEntityToDto)
                .toList();
    }

    @Override
    public FacturaDto obtenerFactura(Long id) {
        Optional<FacturaEntity> facturaEntity = facturaRepository.findById(id);
        return facturaEntity.map(FacturaMapper::facturaEntityToDto).orElse(null);

    }

    @Override
    public FacturaDto crearFactura(FacturaDto facturaDto) {
        FacturaEntity facturaEntity = FacturaEntity.builder()
                .rutCliente(facturaDto.getRutCliente())
                .nombreCliente(facturaDto.getNombreCliente())
                .apellidoPaternoCliente(facturaDto.getApellidoPaternoCliente())
                .apellidoMaternoCliente(facturaDto.getApellidoMaternoCliente())
                .costoConsulta(facturaDto.getCostoConsulta())
                .costoTotalMedicamentos(facturaDto.getCostoTotalMedicamentos())
                .build();
        facturaRepository.save(facturaEntity);

        return FacturaMapper.facturaEntityToDto(facturaEntity);
    }

    @Override
    public void eliminarFactura(Long id) {
        Optional<FacturaEntity> facturaEntity = facturaRepository.findById(id);
        if (!facturaEntity.isPresent()){
            return;
        }
        facturaRepository.deleteById(id);

    }
}
