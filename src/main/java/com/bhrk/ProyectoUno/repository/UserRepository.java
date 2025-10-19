package com.bhrk.ProyectoUno.repository;

import com.bhrk.ProyectoUno.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


public interface UserRepository extends JpaRepository<UserModel, UUID> {
    boolean existsByEmail(String email); //condición que verifica si el email del usuario ya existe
}
