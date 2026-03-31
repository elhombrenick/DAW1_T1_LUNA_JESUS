package com.cibertec.daw1_t1.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El nombre no puede ser nulo")
    @NotBlank
    private String nombres;

    @NotNull
    @NotBlank
    private String apellidos;

    @NotNull
    @NotBlank
    private String carrera;

    @NotNull
    @NotBlank
    private String facultad;

    private String especializacion;
}
