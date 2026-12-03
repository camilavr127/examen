package com.abarrotes.excepcion;

public class ReglaNegocioException extends IllegalArgumentException {

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
