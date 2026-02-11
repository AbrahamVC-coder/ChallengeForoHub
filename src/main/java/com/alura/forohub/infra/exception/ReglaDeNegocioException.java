package com.alura.forohub.infra.exception;

public class ReglaDeNegocioException extends RuntimeException{

    public ReglaDeNegocioException(String mensaje){
        super(mensaje);
    }
}
