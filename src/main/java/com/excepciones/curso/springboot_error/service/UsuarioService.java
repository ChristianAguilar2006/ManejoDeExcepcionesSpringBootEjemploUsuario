package com.excepciones.curso.springboot_error.service;

import org.springframework.stereotype.Service;

import com.excepciones.curso.springboot_error.Models.domain.User;
import com.excepciones.curso.springboot_error.Repositories.IUserRepository;
import com.excepciones.curso.springboot_error.exceptions.UsuarioNoEncontrado;

@Service
public class UsuarioService implements IUserService {

    private final IUserRepository userRepository;

    public UsuarioService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UsuarioNoEncontrado("Usuario no encontrado con id: " + id));
    }

}
