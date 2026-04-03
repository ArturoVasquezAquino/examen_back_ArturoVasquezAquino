package com.example.examen_back_ArturoVasquezAquino.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Persona {
    private Long id;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreDeUsuario;
    private String contrasenia;
    private LocalDate fechaNacimiento;
    private Integer edad;
    private Domicilio domicilio;


}
