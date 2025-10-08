package com.pragma.aww_service.domain.model;


public class Person {

    private final Long id;
    private final String identification;
    private final String name;
    private final String email;

    // Constructor
    public Person(Long id, String identification, String name, String email) {
        if (identification == null || identification.isBlank()) {
            throw new IllegalArgumentException("La identificación no puede estar vacía");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (email == null || !email.matches("^\\S+@\\S+\\.\\S+$")) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }

        this.id = id;
        this.identification = identification;
        this.name = name;
        this.email = email;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getIdentification() {
        return identification;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Person updateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        return new Person(this.id, this.identification, name, this.email);
    }

    public Person updateEmail(String email) {
        if (email == null || !email.matches("^\\S+@\\S+\\.\\S+$")) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }
        return new Person(this.id, this.identification, this.name, email);
    }
}
