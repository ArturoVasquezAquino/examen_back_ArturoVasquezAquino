package com.example.examen_back_ArturoVasquezAquino.Service;
import com.example.examen_back_ArturoVasquezAquino.Model.Domicilio;
import com.example.examen_back_ArturoVasquezAquino.Model.Persona;
import com.example.examen_back_ArturoVasquezAquino.Repository.PersonaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PersonaServiceImp implements PersonaService {

    private final PersonaRepository personaRepository;

    @Override
    public Persona guardar(Persona persona) {
        return personaRepository.guardar(persona);
    }

    @Override
    public Domicilio guardar_domicilio(Domicilio domicilio) {
        return personaRepository.guardar_domicilio(domicilio);
    }

    @Override
    public List<Persona> get_personas(){
        return personaRepository.get_personas();
    }
}
