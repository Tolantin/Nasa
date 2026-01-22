package fr.eni.nasa.service;

import fr.eni.nasa.bo.UserAccount;

/**
 * Logique "métier" liée aux utilisateurs : inscription + profil.
 */
public interface UserService {

    /**
     * Inscrit un utilisateur.
     *
     * @return null si OK, sinon un message d'erreur simple.
     */
    String register(UserAccount userAccount);

    UserAccount readByPseudo(String pseudo);
}
