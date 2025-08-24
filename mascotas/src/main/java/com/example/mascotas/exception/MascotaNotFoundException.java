package com.example.mascotas.exception;

public class MascotaNotFoundException extends RuntimeException{

    public MascotaNotFoundException(Exception ex){
        super(ex);
    }

    public MascotaNotFoundException(Exception ex, String mensaje){
        super(mensaje, ex);
    }
}
