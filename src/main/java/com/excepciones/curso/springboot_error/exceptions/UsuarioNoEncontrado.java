package com.excepciones.curso.springboot_error.exceptions;

public class UsuarioNoEncontrado extends RuntimeException {

    public UsuarioNoEncontrado(String message) {
        super(message);
    }
}
