package com.bhrk.ProyectoUno.mapper;

import com.bhrk.ProyectoUno.dto.UserRequestDTO;
import com.bhrk.ProyectoUno.dto.UserResponseDTO;
import com.bhrk.ProyectoUno.model.UserModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {PhoneMapper.class})
public interface UserMapper {
    UserModel mapToModel(UserRequestDTO dto);
    UserResponseDTO mapToDTO(UserModel model);
}




