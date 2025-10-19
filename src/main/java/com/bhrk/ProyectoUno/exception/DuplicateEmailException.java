package com.bhrk.ProyectoUno.exception;
//toda excepción en java debe heredar de otra clase
public class DuplicateEmailException extends RuntimeException { //RuntimeException se usa para excepciones verificadas (logica de negocio, no factores externos)
    public DuplicateEmailException(String email) {
        super("El correo " + email + " ya existe"); //super significa llamar o acceder a algo de la clase padre, este es el mensaje de la exception
    }
}
