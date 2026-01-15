package fr.eni.nasa.dal;

import fr.eni.nasa.bo.Astronaut;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AstronautRepositorySQL implements AstronautRepository {

    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public AstronautRepositorySQL(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public void create(Astronaut astronaut) {
        String sql = "INSERT into dbo.Astronaut (firstname, lastname, birthday) values (:firstname, :lastname, :birthday)";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("firstname", astronaut.getFirstname());
        map.addValue("lastname", astronaut.getLastname());
        map.addValue("birthday", astronaut.getBirthday());

        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public void displayFirstname() {
        String sql = "SELECT firstname FROM dbo.Astronaut";
        List<String> firstnames = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> rs.getString("firstname")
        );
        firstnames.forEach(System.out::println);
    }

    @Override
    public void displayAverage() {

    }
}

//String sql = "INSERT into dbo.Astronaut (name, lastname) " +
//                                  "value(:name, :lastname)";
//String sql = "SELECT * FROM dbo.Astronaut";
//String sql = "SELECT * FROM dbo.Astronaut where id=:id";
//String sql = "DELETE * FROM dbo.Astronaut where id=:id";
//String sql = "UPDATE dbo.Astronaut set name=:name, lastname=:lastname where id=:id";
