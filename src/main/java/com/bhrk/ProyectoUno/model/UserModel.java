package com.bhrk.ProyectoUno.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity //tabla para db
@Getter
@Setter
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;
    private String name;
    private String email;
    private String password;
    //mapeado de user de PhoneModel, si guardo un usuario tambien se guardan sus telefonos automaticamente, y elimino un telefono de la lista tambien se elimina de la DB
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true) //uno a muchos, un usuario puede tener muchos telefonos
    private List<PhoneModel> phones; //entidad embebida o lista de objetos
    private Date creationDate;
    private Date modifiedDate;
    private Date lastLoginDate;
    private UUID token;
    private boolean active;
}
