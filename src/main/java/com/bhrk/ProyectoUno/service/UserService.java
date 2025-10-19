package com.bhrk.ProyectoUno.service;

import com.bhrk.ProyectoUno.dto.UserRequestDTO;
import com.bhrk.ProyectoUno.dto.UserResponseDTO;

public interface UserService {
    UserResponseDTO create(UserRequestDTO userRequestDTO);
}
