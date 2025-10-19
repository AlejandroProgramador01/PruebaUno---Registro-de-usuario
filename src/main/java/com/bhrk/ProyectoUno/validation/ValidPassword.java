package com.bhrk.ProyectoUno.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented //Indica que esta anotación aparecerá en la documentación generada (por ejemplo, con JavaDoc).
@Constraint(validatedBy = PasswordValidator.class) //enlaza esta anotación personalizada con la clase PasswordValidator, que contiene la lógica para validar la contraseña
@Target({ElementType.FIELD}) //define dónde se puede usar la anotación: en este caso, solo sobre atributos (campos) de una clase.
@Retention(RetentionPolicy.RUNTIME) //hace que la anotación esté disponible en tiempo de ejecución, para que Spring la detecte y ejecute la validación.
public @interface ValidPassword { //declara una anotación personalizada llamada @ValidPassword.
    String message() default "La contraseña no cumple con el formato requerido"; //define el mensaje de error por defecto si la validación falla.
    //Son configuraciones estándar que permiten agrupar validaciones o asociar metadatos (rara vez se modifican).
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}