package com.example.examen_back_ArturoVasquezAquino.Repository;
import com.example.examen_back_ArturoVasquezAquino.Model.Domicilio;
import com.example.examen_back_ArturoVasquezAquino.Model.Persona;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Repository
@RequiredArgsConstructor
public class PersonaRepositoryImp implements PersonaRepository {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Persona> rowMapper = (rm, num)->
    {
        Persona persona = new Persona();
        persona.setId(rm.getLong("id"));
        persona.setNombre(rm.getString("nombre"));
        persona.setApellidoPaterno(rm.getString("apellido_paterno"));
        persona.setApellidoMaterno(rm.getString("apellido_materno"));
        persona.setNombreDeUsuario(rm.getString("nombre_de_usuario"));
        persona.setContrasenia(rm.getString("contrasenia"));
        persona.setFechaNacimiento(rm.getObject("fecha_nacimiento", LocalDate.class));
        return persona;
    };

    private final RowMapper<Domicilio> rowMapperDom = (rm, num)->
    {
        Domicilio domicilio = new Domicilio();
        domicilio.setId(rm.getLong("id"));
        domicilio.setNumeroExterior(rm.getInt("numero_exterior"));
        domicilio.setNumeroInterior(rm.getInt("numero_interior"));
        domicilio.setColonia(rm.getString("colonia"));
        domicilio.setCodigoPostal(rm.getInt("codigo_postal"));
        domicilio.setCiudad(rm.getString("ciudad"));
        return domicilio;
    };


    @Override
    public Persona guardar(Persona persona) {
        Long id = persona.getId();
        if(id == null){
            String sql = "INSERT INTO Persona (nombre, apellido_paterno, apellido_materno, nombre_de_usuario, contrasenia, fecha_nacimiento, domicilio) VALUES (?, ?, ?, ?, ?, ?, ?)";
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(connection ->
            {
                PreparedStatement preparedStatement = connection.prepareStatement(sql, new String[]{"id"});
                preparedStatement.setString(1, persona.getNombre());
                preparedStatement.setString(2, persona.getApellidoPaterno());
                preparedStatement.setString(3, persona.getApellidoMaterno());
                preparedStatement.setString(4, persona.getNombreDeUsuario());
                preparedStatement.setString(5, persona.getContrasenia());
                preparedStatement.setObject(6, persona.getFechaNacimiento());
                preparedStatement.setLong(7, persona.getDomicilio().getId());
                return preparedStatement;
            }, keyHolder);
            persona.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
        }
        return persona;
    }

    @Override
    public Domicilio guardar_domicilio(Domicilio domicilio) {
        Long id = domicilio.getId();
        if(id == null){
            String sql = "INSERT INTO domicilio (numero_exterior, numero_interior, colonia, codigo_postal, ciudad) VALUES (?, ?, ?, ?, ?)";
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update (connection ->
            {
                PreparedStatement preparedStatement = connection.prepareStatement(sql, new String[]{"id"});
                preparedStatement.setInt(1, domicilio.getNumeroExterior());
                preparedStatement.setInt(2, domicilio.getNumeroInterior());
                preparedStatement.setString(3, domicilio.getColonia());
                preparedStatement.setInt(4, domicilio.getCodigoPostal());
                preparedStatement.setString(5, domicilio.getCiudad());
                return preparedStatement;
            }, keyHolder);
            domicilio.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
        }
        return domicilio;
    }

    @Override
    public List<Persona> get_personas(){
        String sql = " SELECT * FROM  Persona JOIN domicilio ON Persona.id = domicilio.id";
        return jdbcTemplate.query(sql, rs ->
        {
            List<Persona> personas = new ArrayList<>();
            while (rs.next()){
                Persona persona = rowMapper.mapRow(rs, rs.getRow());
                Domicilio domicilio = rowMapperDom.mapRow(rs, rs.getRow());
                assert persona != null;
                LocalDate nacimiento = persona.getFechaNacimiento();
                LocalDate Hoy = LocalDate.now();
                Period periodo = Period.between(nacimiento, Hoy);
                Integer edad = periodo.getYears();
                persona.setDomicilio(domicilio);
                persona.setEdad(edad);
                personas.add(persona);
            }
            return personas;
        });
    }
}

