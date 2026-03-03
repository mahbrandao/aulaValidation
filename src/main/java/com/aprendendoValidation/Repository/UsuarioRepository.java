package com.aprendendoValidation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aprendendoValidation.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
