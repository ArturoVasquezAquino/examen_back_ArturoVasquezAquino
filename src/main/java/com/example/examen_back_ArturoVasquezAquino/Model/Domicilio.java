package com.example.examen_back_ArturoVasquezAquino.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Domicilio {
    private Long id;
    private Integer numeroExterior;
    private Integer numeroInterior;
    private String colonia;
    private Integer codigoPostal;
    private String ciudad;
}
