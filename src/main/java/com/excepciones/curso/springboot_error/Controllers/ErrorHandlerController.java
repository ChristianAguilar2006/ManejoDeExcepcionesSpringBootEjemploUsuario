package com.excepciones.curso.springboot_error.Controllers;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.excepciones.curso.springboot_error.Models.ErrorDTO;

@RestControllerAdvice
public class ErrorHandlerController {

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<ErrorDTO> divisionByZero(ArithmeticException exception) {

        ErrorDTO errorDTO = new ErrorDTO(exception.getMessage(), "INDETERMINACION",
                HttpStatus.INTERNAL_SERVER_ERROR.value(), new Date());
        return ResponseEntity.internalServerError().body(errorDTO);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorDTO> pageNotFound(NoHandlerFoundException exception) {

        ErrorDTO error = new ErrorDTO("API REST NO EXISTENTE", exception.getMessage(),
                HttpStatus.NOT_FOUND.value(), new Date());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

    }

    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<ErrorDTO> numberFormatException(NumberFormatException exception) {
        ErrorDTO errorDTO = new ErrorDTO(
                exception.getMessage(),
                "NUMERO NO PARSEABLE",
                HttpStatus.BAD_REQUEST.value(),
                new Date());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorDTO);
    }

}
