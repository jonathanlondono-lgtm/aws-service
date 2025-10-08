package com.pragma.aww_service.infraestructure.adapter.in.web.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SavePersonRequest {

    @NotBlank(message = "La identificación no puede estar vacía")
    private String identification;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @Email(message = "El email debe tener un formato válido")
    @NotBlank(message = "El email no puede estar vacío")
    private String email;
}
