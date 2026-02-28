package com.excepciones.curso.springboot_error.Controllers;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.excepciones.curso.springboot_error.Models.ErrorDTO;
import com.excepciones.curso.springboot_error.exceptions.UsuarioNoEncontrado;

@RestControllerAdvice
public class UsuarioControllerHandler {

    @ExceptionHandler(UsuarioNoEncontrado.class)
    public ResponseEntity<ErrorDTO> usuarioNoEncontrado(UsuarioNoEncontrado exception) {

        ErrorDTO errorDTO = new ErrorDTO("USUARIO NO ENCONTRADO", exception.getMessage(),
                HttpStatus.NOT_FOUND.value(), new Date());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorDTO);
    }

}
