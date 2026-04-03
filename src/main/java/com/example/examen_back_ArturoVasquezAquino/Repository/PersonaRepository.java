package com.example.examen_back_ArturoVasquezAquino.Repository;
import com.example.examen_back_ArturoVasquezAquino.Model.Domicilio;
import com.example.examen_back_ArturoVasquezAquino.Model.Persona;

import java.util.List;

public interface PersonaRepository {
    List<Persona> get_personas();
    Persona guardar(Persona persona);
    Domicilio guardar_domicilio(Domicilio domicilio);
}
