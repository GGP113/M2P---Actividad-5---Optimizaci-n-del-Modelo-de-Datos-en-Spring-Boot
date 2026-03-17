package com.gestion.proyectos.sistema_proyectos.model.entity;

import com.gestion.proyectos.sistema_proyectos.model.embeddable.*;
import com.gestion.proyectos.sistema_proyectos.model.enums.*;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "proyectos")

public class Proyecto extends BaseEntity {

    @Embedded
    private ContactoCliente contactoCliente;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoProyecto estadoProyecto;

    @Enumerated(EnumType.STRING)
    private Prioridad prioridad;


}
