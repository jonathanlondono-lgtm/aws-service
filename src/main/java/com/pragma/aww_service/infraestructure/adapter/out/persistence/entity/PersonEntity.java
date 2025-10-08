package com.pragma.aww_service.infraestructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "persona")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "identificacion", unique = true, nullable = false)
    private String identification;

    @Column(name = "nombre", nullable = false)
    private String name;

    @Column(name = "email", nullable = false)
    private String email;
}
