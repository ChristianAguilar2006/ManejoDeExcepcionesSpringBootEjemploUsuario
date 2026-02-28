package com.excepciones.curso.springboot_error.Repositories;

import java.util.Optional;

import com.excepciones.curso.springboot_error.Models.domain.User;

public interface IUserRepository {

    Optional<User> findById(Long id);

}
