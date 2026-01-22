package fr.eni.nasa.repository;

import fr.eni.nasa.bo.Astronaut;
import fr.eni.nasa.rowMapper.AstronautRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AstronautDaoSql implements AstronautDao {

    JdbcTemplate jdbcTemplate;
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public AstronautDaoSql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public void createAstronaut(Astronaut astronaut) {
        String sql = "insert into astronaut (firstname, lastname, birthday, missions) values (:firstname, :lastname, :birthday, :missions)";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("firstname", astronaut.getFirstname());
        map.addValue("lastname", astronaut.getLastname());
        map.addValue("birthday", astronaut.getBirthday());
        map.addValue("missions", astronaut.getMissions());

        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public List<Astronaut> readAll() {
        String sql = "select id, firstname, lastname, birthday, missions from astronaut";
        return jdbcTemplate.query(sql, new AstronautRowMapper());
    }

    @Override
    public Astronaut readById(long id) {
        String sql = "select id, firstname, lastname, birthday, missions from astronaut where id=:id";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id", id);

        List<Astronaut> list = namedParameterJdbcTemplate.query(sql, map, new AstronautRowMapper());
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public void updateAstronaut(Astronaut astronaut) {
        String sql = "update astronaut set firstname=:firstname, lastname=:lastname, birthday=:birthday, missions=:missions where id=:id";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id", astronaut.getId());
        map.addValue("firstname", astronaut.getFirstname());
        map.addValue("lastname", astronaut.getLastname());
        map.addValue("birthday", astronaut.getBirthday());
        map.addValue("missions", astronaut.getMissions());

        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public void deleteAstronaut(long id) {
        String sql = "delete from astronaut where id=:id";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("id", id);

        namedParameterJdbcTemplate.update(sql, map);
    }
}
