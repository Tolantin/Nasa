package fr.eni.nasa.repository;

import fr.eni.nasa.bo.UserAccount;

/**
 * Accès à la table utilisateur / roles.
 *
 * Objectif :
 * - inscription (INSERT)
 * - profil (SELECT)
 */
public interface UserDao {

    boolean pseudoExists(String pseudo);

    boolean emailExists(String email);

    void createUser(UserAccount userAccount);

    void addRole(String pseudo, String role);

    UserAccount readByPseudo(String pseudo);
}
