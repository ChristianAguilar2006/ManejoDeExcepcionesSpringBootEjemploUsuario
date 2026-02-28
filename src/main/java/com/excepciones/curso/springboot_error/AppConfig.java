package com.excepciones.curso.springboot_error;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.excepciones.curso.springboot_error.Models.domain.User;

@Configuration
public class AppConfig {

    @Bean
    public List<User> users() {
        return List.of(
                new User("CHRISTIAN", "AGUILAR", 1L),
                new User("KERENA", "MADRONERO", 2L));
    }
}