package com.excepciones.curso.springboot_error.Models.domain;

public class User {

    private String name;
    private String lastName;
    private Long id;

    public User() {
    }

    public User(String name, String lastName, Long id) {
        this.name = name;
        this.lastName = lastName;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

}
