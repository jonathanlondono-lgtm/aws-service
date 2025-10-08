package com.pragma.aww_service.domain.util;

public class PersonMessages {
    public static final String PERSON_NOT_FOUND = "Persona no encontrada con identificación: %s";
    public static final String PERSON_ALREADY_EXISTS = "Ya existe una persona con la identificación: %s";
    public static final String PERSON_SAVED_SUCCESSFULLY = "Persona guardada exitosamente";
    public static final String INVALID_IDENTIFICATION = "El número de identificación no puede estar vacío";
    public static final String INVALID_NAME = "El nombre no puede estar vacío";
    public static final String INVALID_EMAIL = "El email debe tener un formato válido";

    private PersonMessages() {
        // Utility class
    }
}
