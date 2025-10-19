package com.bhrk.ProyectoUno.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;
import java.util.UUID;
@NoArgsConstructor //constructores vacíos
@AllArgsConstructor //constructores sobrecargados
@Getter
@Setter
public class UserResponseDTO {
    private UUID id;
    private Date creationDate;
    private Date modifiedDate;
    private Date lastLoginDate;
    private UUID token;
    private boolean active;
}
