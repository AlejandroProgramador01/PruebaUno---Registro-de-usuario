package com.bhrk.ProyectoUno.service;

import com.bhrk.ProyectoUno.dto.UserRequestDTO;
import com.bhrk.ProyectoUno.dto.UserResponseDTO;
import com.bhrk.ProyectoUno.exception.DuplicateEmailException;
import com.bhrk.ProyectoUno.mapper.UserMapper;
import com.bhrk.ProyectoUno.model.UserModel;
import com.bhrk.ProyectoUno.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Collections;
import java.util.Date;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    private UserRepository userRepository;
    private UserMapper userMapper;
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userMapper = mock(UserMapper.class);
        userService = new UserServiceImpl(userRepository, userMapper);
    }

    @Test
    void create_whenEmailDoesNotExist_savesAndReturnsDto() {
        // Arrange
        UserRequestDTO req = new UserRequestDTO();
        req.setName("Test");
        req.setEmail("test@example.com");
        req.setPassword("Abc12345");
        req.setPhones(Collections.emptyList());

        UserModel toSave = new UserModel();
        toSave.setName("Test");
        toSave.setEmail("test@example.com");
        toSave.setPassword("Abc12345");
        toSave.setPhones(Collections.emptyList());

        // mapper debe convertir el dto a model
        when(userMapper.mapToModel(req)).thenReturn(toSave);

        // repo says email doesn't exist
        when(userRepository.existsByEmail(req.getEmail())).thenReturn(false);

        // repository.save devuelve el mismo objeto con id simulado
        UserModel saved = new UserModel();
        saved.setId(UUID.randomUUID());
        saved.setName(toSave.getName());
        saved.setEmail(toSave.getEmail());
        saved.setPassword(null); // no queremos exponer
        saved.setPhones(Collections.emptyList());
        saved.setCreationDate(new Date());
        saved.setModifiedDate(new Date());
        saved.setLastLoginDate(new Date());
        saved.setToken(UUID.randomUUID());
        saved.setActive(true);

        when(userRepository.save(any(UserModel.class))).thenReturn(saved);

        UserResponseDTO respDto = new UserResponseDTO();
        respDto.setId(saved.getId());
        respDto.setCreationDate(saved.getCreationDate());
        respDto.setModifiedDate(saved.getModifiedDate());
        respDto.setLastLoginDate(saved.getLastLoginDate());
        respDto.setToken(saved.getToken());
        respDto.setActive(saved.isActive());

        when(userMapper.mapToDTO(saved)).thenReturn(respDto);

        // Act
        UserResponseDTO result = userService.create(req);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(saved.getId());

        // Verificar que guardó un UserModel (y que el repo.save fue llamado)
        ArgumentCaptor<UserModel> captor = ArgumentCaptor.forClass(UserModel.class);
        verify(userRepository, times(1)).save(captor.capture());
        UserModel captured = captor.getValue();
        assertThat(captured.getEmail()).isEqualTo("test@example.com");
        assertThat(captured.getCreationDate()).isNotNull();
        assertThat(captured.getToken()).isNotNull();
    }

    @Test
    void create_whenEmailExists_throwsDuplicateEmailException() {
        // Arrange
        UserRequestDTO req = new UserRequestDTO();
        req.setEmail("exists@example.com");

        when(userRepository.existsByEmail(req.getEmail())).thenReturn(true);

        // Act & Assert
        assertThatThrownBy(() -> userService.create(req))
                .isInstanceOf(DuplicateEmailException.class)
                .hasMessageContaining("correo electrónico");

        // verify save never called
        verify(userRepository, never()).save(any());
    }
}
