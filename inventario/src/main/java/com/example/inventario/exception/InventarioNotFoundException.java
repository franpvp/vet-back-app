package com.example.inventario.exception;

public class InventarioNotFoundException extends RuntimeException{

    public InventarioNotFoundException(Exception ex) {
        super(ex);
    }

    public InventarioNotFoundException(Exception ex, String mensaje) {
        super(mensaje, ex);
    }
}
