package com.example.gestion_clientes.exception;

public class ClienteNotFoundException extends RuntimeException{

    public ClienteNotFoundException(Exception ex, String mensaje){
        super(mensaje, ex);
    }
}
