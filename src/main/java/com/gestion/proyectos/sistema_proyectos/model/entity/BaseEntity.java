package com.gestion.proyectos.sistema_proyectos.model.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;

@MappedSuperclass

@Getter
@Setter

public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;


    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
