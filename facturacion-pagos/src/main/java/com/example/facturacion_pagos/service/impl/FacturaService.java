package com.example.facturacion_pagos.service.impl;

import com.example.facturacion_pagos.dto.FacturaDto;

import java.util.List;

public interface FacturaService {

    List<FacturaDto> obtenerFacturas();
    FacturaDto obtenerFactura(Long id);
    FacturaDto crearFactura(FacturaDto facturaDto);
    void eliminarFactura(Long id);

}
