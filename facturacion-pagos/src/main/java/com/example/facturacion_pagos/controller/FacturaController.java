package com.example.facturacion_pagos.controller;

import com.example.facturacion_pagos.dto.EliminarFacturaDto;
import com.example.facturacion_pagos.dto.FacturaDto;
import com.example.facturacion_pagos.service.impl.FacturaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/facturas/v1")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping
    public ResponseEntity<List<FacturaDto>> obtenerFacturas(){
        List<FacturaDto> listaFacturas = facturaService.obtenerFacturas();
        return ResponseEntity.ok(listaFacturas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacturaDto> obtenerFacturaById(@PathVariable Long id){
        FacturaDto facturaDto = facturaService.obtenerFactura(id);
        return ResponseEntity.ok(facturaDto);
    }

    @PostMapping("/crearFactura")
    public ResponseEntity<FacturaDto> crearFactura(@RequestBody FacturaDto facturaDto){
        FacturaDto facturaDtoCreada = facturaService.crearFactura(facturaDto);
        return ResponseEntity.ok(facturaDtoCreada);
    }

    @PostMapping("/{id}")
    public ResponseEntity<EliminarFacturaDto> eliminarFacturaById(@PathVariable Long id){
        EliminarFacturaDto eliminarFacturaDto = new EliminarFacturaDto("Factura eliminada exitosamente con id: " + id);
        facturaService.eliminarFactura(id);
        return ResponseEntity.ok(eliminarFacturaDto);
    }
}
