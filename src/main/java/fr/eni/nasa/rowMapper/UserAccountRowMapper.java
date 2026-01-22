package fr.eni.nasa.rowMapper;

import fr.eni.nasa.bo.UserAccount;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Transforme une ligne SQL (ResultSet) en objet UserAccount.
 */
public class UserAccountRowMapper implements RowMapper<UserAccount> {

    @Override
    public UserAccount mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new UserAccount(
                rs.getLong("id"),
                rs.getString("pseudo"),
                rs.getString("email"),
                rs.getString("password")
        );
    }
}
