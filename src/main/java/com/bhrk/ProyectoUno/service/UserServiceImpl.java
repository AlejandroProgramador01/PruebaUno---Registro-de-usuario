package com.bhrk.ProyectoUno.service;

import com.bhrk.ProyectoUno.dto.UserRequestDTO;
import com.bhrk.ProyectoUno.dto.UserResponseDTO;
import com.bhrk.ProyectoUno.exception.DuplicateEmailException;
import com.bhrk.ProyectoUno.mapper.UserMapper;
import com.bhrk.ProyectoUno.model.UserModel;
import com.bhrk.ProyectoUno.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service //dice que aquí hay logica de negocio
@RequiredArgsConstructor //constructores para constantes
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override //sobreescribe
    public UserResponseDTO create(UserRequestDTO userRequestDTO) {
        if (userRepository.existsByEmail(userRequestDTO.getEmail())) {
            throw new DuplicateEmailException("El correo electrónico ya está en uso");
        }

        UserModel userModel = userMapper.mapToModel(userRequestDTO);

        if (userModel.getPhones() != null) {
            userModel.getPhones().forEach(phone -> phone.setUser(userModel));
        }

        userModel.setCreationDate(new Date());
        userModel.setModifiedDate(new Date());
        userModel.setLastLoginDate(new Date());
        userModel.setToken(UUID.randomUUID());
        userModel.setActive(true);

        UserModel userSaved = userRepository.save(userModel);
        return userMapper.mapToDTO(userSaved);
    }
}
