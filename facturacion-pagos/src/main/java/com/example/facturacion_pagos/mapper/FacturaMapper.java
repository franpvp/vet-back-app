package com.example.facturacion_pagos.mapper;

import com.example.facturacion_pagos.dto.FacturaDto;
import com.example.facturacion_pagos.persistence.entity.FacturaEntity;

public class FacturaMapper {

    public static FacturaEntity facturaDtoToEntity(FacturaDto facturaDto){
        return FacturaEntity.builder()
                .rutCliente(facturaDto.getRutCliente())
                .nombreCliente(facturaDto.getNombreCliente())
                .apellidoPaternoCliente(facturaDto.getApellidoPaternoCliente())
                .apellidoMaternoCliente(facturaDto.getApellidoMaternoCliente())
                .costoConsulta(facturaDto.getCostoConsulta())
                .costoTotalMedicamentos(facturaDto.getCostoTotalMedicamentos())
                .build();
    }

    public static FacturaDto facturaEntityToDto(FacturaEntity facturaEntity){
        return FacturaDto.builder()
                .rutCliente(facturaEntity.getRutCliente())
                .nombreCliente(facturaEntity.getNombreCliente())
                .apellidoPaternoCliente(facturaEntity.getApellidoPaternoCliente())
                .apellidoMaternoCliente(facturaEntity.getApellidoMaternoCliente())
                .costoConsulta(facturaEntity.getCostoConsulta())
                .costoTotalMedicamentos(facturaEntity.getCostoTotalMedicamentos())
                .build();
    }
}
