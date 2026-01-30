package com.example.inventario_backemd.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventario_backemd.model.User;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}
