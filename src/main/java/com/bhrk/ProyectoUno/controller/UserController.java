package com.bhrk.ProyectoUno.controller;

import com.bhrk.ProyectoUno.dto.UserRequestDTO;
import com.bhrk.ProyectoUno.dto.UserResponseDTO;
import com.bhrk.ProyectoUno.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //esta clase maneja solicitudes REST (y todos los métodos devuelven JSON)
@RequestMapping("/api/users") //define el path base del endpoint (enlace)
@RequiredArgsConstructor //constructores para constantes
public class UserController {
    private final UserService userService;
    @PostMapping("/register") //responde a solicitudes POST /api/users/register.
    public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody UserRequestDTO userRequestDTO) { //@Valid es para que reconozca el @Pattern deL UserRequestDTO, @RequestBody convierte automáticamente el JSON recibido en un objeto UserRequestDTO
        UserResponseDTO response = userService.create(userRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}