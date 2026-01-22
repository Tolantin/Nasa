package fr.eni.nasa.rowMapper;

import fr.eni.nasa.bo.Astronaut;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AstronautRowMapper implements RowMapper<Astronaut> {

    @Override
    public Astronaut mapRow(ResultSet rs, int rowNum) throws SQLException {
        Astronaut astronaut = new Astronaut();
        astronaut.setId(rs.getLong("id"));
        astronaut.setFirstname(rs.getString("firstname"));
        astronaut.setLastname(rs.getString("lastname"));

        // birthday peut etre NULL
        if (rs.getDate("birthday") != null) {
            astronaut.setBirthday(rs.getDate("birthday").toLocalDate());
        }

        astronaut.setMissions(rs.getString("missions"));
        return astronaut;
    }
}
