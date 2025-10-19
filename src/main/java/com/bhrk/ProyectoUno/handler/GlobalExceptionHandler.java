package com.bhrk.ProyectoUno.handler;

import com.bhrk.ProyectoUno.exception.DuplicateEmailException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice   //Esta clase puede atrapar excepciones lanzadas desde cualquier controlador y devolver una respuesta REST (JSON) personalizada
public class GlobalExceptionHandler {
    @ExceptionHandler(DuplicateEmailException.class) //indica a Spring qué tipo de excepción debe capturar ese metodo
    public ResponseEntity<Map<String, String>> handleException(Exception ex) { //ResponseEntity dice que será respuesta http, map<String, String> que será un JSON clave valor
        return ResponseEntity
                .status(HttpStatus.CONFLICT) // 409: conflicto, ya existe el recurso
                .body(Map.of("mensaje", ex.getMessage())); // {"mensaje": "El correo ... ya existe"}
    }

    @ExceptionHandler(MethodArgumentNotValidException.class) // Intercepta todas las excepciones que ocurren por validaciones fallidas de DTO (@Valid)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) { //devuelve una respuesta HTTP con cuerpo tipo {"mensaje": "texto"}
        Map<String, String> errorResponse = new HashMap<>(); //creo un Map para almacenar la respuesta con el formato {"mensaje": "texto"}
        String errorMessage = ex.getBindingResult().getFieldError().getDefaultMessage(); // Obtengo el primer mensaje de error del campo que falló la validación
        errorResponse.put("mensaje", errorMessage); // Guardo el mensaje dentro del Map
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse); // Retorno la respuesta con código 400 (Bad Request)
    }
}



