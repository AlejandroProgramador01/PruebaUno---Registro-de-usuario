package com.bhrk.ProyectoUno.dto;

import com.bhrk.ProyectoUno.validation.ValidPassword;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.Pattern;


import java.util.List;
@NoArgsConstructor //constructores vacíos
@AllArgsConstructor //constructores sobrecargados
@Getter
@Setter
public class UserRequestDTO {
    private String name;
    @Pattern( //obliga a que el campo email tenga forma de texto@dominio.ext.
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "El formato del correo no es válido"
    )
    private String email;
    @ValidPassword
    private String password;
    private List<PhoneDTO> phones;
}
