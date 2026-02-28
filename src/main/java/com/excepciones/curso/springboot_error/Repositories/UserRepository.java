package com.excepciones.curso.springboot_error.Repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.excepciones.curso.springboot_error.Models.domain.User;

@Repository
public class UserRepository implements IUserRepository {

    private final List<User> users;

    public UserRepository(List<User> users) {
        this.users = users;
    }

    @Override
    public Optional<User> findById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

}
