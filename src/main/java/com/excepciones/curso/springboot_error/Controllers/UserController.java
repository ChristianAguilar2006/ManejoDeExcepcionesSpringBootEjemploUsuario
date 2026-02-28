package com.excepciones.curso.springboot_error.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.excepciones.curso.springboot_error.Models.domain.User;
import com.excepciones.curso.springboot_error.service.IUserService;

@RestController
@RequestMapping("/api")
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/buscar/{id}")
    public User findById(@PathVariable Long id) {
        return userService.findById(id);
    }

}
