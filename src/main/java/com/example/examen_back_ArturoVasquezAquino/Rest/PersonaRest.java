package com.example.examen_back_ArturoVasquezAquino.Rest;
import com.example.examen_back_ArturoVasquezAquino.Model.Domicilio;
import com.example.examen_back_ArturoVasquezAquino.Model.Persona;
import com.example.examen_back_ArturoVasquezAquino.Service.PersonaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persona")
@CrossOrigin(origins = "http://localhost:4200")
public class PersonaRest {

    private final PersonaService personaService;
    public PersonaRest(PersonaService personaService) {
        this.personaService = personaService;
    }
    @GetMapping("/all")
    public List<Persona> get_personas(){return personaService.get_personas();}

    @PostMapping("/persona")
    public ResponseEntity<Persona> guardar(@RequestBody Persona persona){
        Persona newPersona = personaService.guardar(persona);
        return ResponseEntity.ok(newPersona);
    }

    @PostMapping("/domicilio")
    public ResponseEntity<Domicilio> guardar_domicilio(@RequestBody Domicilio domicilio){
        Domicilio newDomicilio = personaService.guardar_domicilio(domicilio);
        return ResponseEntity.ok(newDomicilio);
    }
}
