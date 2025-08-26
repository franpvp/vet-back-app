package com.example.gestion_clientes.exception;

public class MensajeNotFoundException extends RuntimeException{

    public MensajeNotFoundException(String mensaje){
        super(mensaje);
    }

    public MensajeNotFoundException(Exception ex, String mensaje){
        super(mensaje, ex);
    }

}
