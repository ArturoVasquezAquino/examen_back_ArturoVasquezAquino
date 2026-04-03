package com.example.examen_back_ArturoVasquezAquino.Service;
import com.example.examen_back_ArturoVasquezAquino.Model.Domicilio;
import com.example.examen_back_ArturoVasquezAquino.Model.Persona;

import java.util.List;

public interface  PersonaService {
    Persona guardar(Persona persona);
    Domicilio guardar_domicilio(Domicilio domicilio);
    List<Persona> get_personas();
}

