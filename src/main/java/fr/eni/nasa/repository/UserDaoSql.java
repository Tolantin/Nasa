package fr.eni.nasa.repository;

import fr.eni.nasa.bo.UserAccount;
import fr.eni.nasa.rowMapper.UserAccountRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoSql implements UserDao {

    // JdbcTemplate = exécution de requêtes SQL simples
    JdbcTemplate jdbcTemplate;

    // NamedParameterJdbcTemplate = requêtes SQL avec :param (plus lisible)
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public UserDaoSql(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public boolean pseudoExists(String pseudo) {
        String sql = "select count(*) from profil where pseudo = :pseudo";
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("pseudo", pseudo);

        Integer count = namedParameterJdbcTemplate.queryForObject(sql, map, Integer.class);
        return count != null && count > 0;
    }

    @Override
    public boolean emailExists(String email) {
        String sql = "select count(*) from profil where email = :email";
        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("email", email);

        Integer count = namedParameterJdbcTemplate.queryForObject(sql, map, Integer.class);
        return count != null && count > 0;
    }

    @Override
    public void createUser(UserAccount userAccount) {
        // on active le compte dès l'inscription (actif = 1)
        String sql = "insert into profil (pseudo, email, password, actif) values (:pseudo, :email, :password, :actif)";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("pseudo", userAccount.getPseudo());
        map.addValue("email", userAccount.getEmail());
        map.addValue("password", userAccount.getPassword());
        map.addValue("actif", 1);

        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public void addRole(String pseudo, String role) {
        String sql = "insert into roles (pseudo, role) values (:pseudo, :role)";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("pseudo", pseudo);
        map.addValue("role", role);

        namedParameterJdbcTemplate.update(sql, map);
    }

    @Override
    public UserAccount readByPseudo(String pseudo) {
        String sql = "select id, pseudo, email, password from profil where pseudo = :pseudo";

        MapSqlParameterSource map = new MapSqlParameterSource();
        map.addValue("pseudo", pseudo);

        List<UserAccount> list = namedParameterJdbcTemplate.query(sql, map, new UserAccountRowMapper());
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
