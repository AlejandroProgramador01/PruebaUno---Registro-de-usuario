package com.bhrk.ProyectoUno.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor //constructores vacíos
@AllArgsConstructor //constructores sobrecargados
@Getter
@Setter
public class PhoneDTO {
    private String number;
    private String cityCode;
    private String countryCode;
}
