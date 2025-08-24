package com.example.facturacion_pagos.exception;

public class FacturaNotFoundException extends RuntimeException{

    public FacturaNotFoundException(Exception ex){
        super(ex);
    }

    public FacturaNotFoundException(Exception ex, String mensaje){
        super(mensaje, ex);
    }
}
