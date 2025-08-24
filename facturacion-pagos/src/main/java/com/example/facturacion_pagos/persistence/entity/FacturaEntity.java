package com.example.facturacion_pagos.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "FACTURA")
public class FacturaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "RUT_CLIENTE")
    private String rutCliente;
    @Column(name = "NOMBRE_CLIENTE")
    private String nombreCliente;
    @Column(name = "APELLIDO_PATERNO_CLIENTE")
    private String apellidoPaternoCliente;
    @Column(name = "APELLIDO_MATERNO_CLIENTE")
    private String apellidoMaternoCliente;
    @Column(name = "COSTO_CONSULTA")
    private Double costoConsulta;
    @Column(name = "COSTO_MEDICAMENTOS")
    private Double costoTotalMedicamentos;


}
