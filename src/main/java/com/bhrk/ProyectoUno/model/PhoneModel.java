package com.bhrk.ProyectoUno.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity //tabla para db
@Getter
@Setter
public class PhoneModel {
    @Id //asigna pk
    @GeneratedValue //auto increment
    private Long id;
    private String number;
    private String cityCode;
    private String countryCode;
    @ManyToOne //muchos a uno, porque muchos telefonos pertenecen a un unico usuario
    @JoinColumn(name = "user_id") // FK hacia UserModel
    private UserModel user;
}
