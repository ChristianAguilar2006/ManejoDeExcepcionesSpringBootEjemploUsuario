package com.excepciones.curso.springboot_error.service;

import com.excepciones.curso.springboot_error.Models.domain.User;

public interface IUserService {
    User findById(Long id);
}
