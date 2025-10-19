package com.bhrk.ProyectoUno.mapper;

import com.bhrk.ProyectoUno.dto.PhoneDTO;
import com.bhrk.ProyectoUno.model.PhoneModel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PhoneMapper {
    PhoneModel mapToModel(PhoneDTO phoneDTO);
    PhoneDTO mapToDTO(PhoneModel phoneModel);
}
