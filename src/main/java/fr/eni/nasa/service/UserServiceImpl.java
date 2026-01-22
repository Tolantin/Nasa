package fr.eni.nasa.service;

import fr.eni.nasa.bo.UserAccount;
import fr.eni.nasa.repository.UserDao;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    // Service = on orchestre les étapes (vérifs + DAO)
    UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public String register(UserAccount userAccount) {

        // Vérifs simples côté serveur (on ne fait pas de regex/validation avancée)
        if (userAccount.getPseudo() == null || userAccount.getPseudo().isBlank()) {
            return "Pseudo obligatoire";
        }
        if (userAccount.getEmail() == null || userAccount.getEmail().isBlank()) {
            return "Email obligatoire";
        }
        if (userAccount.getPassword() == null || userAccount.getPassword().isBlank()) {
            return "Mot de passe obligatoire";
        }

        // Unicité (évite 2 comptes avec le même pseudo / email)
        if (userDao.pseudoExists(userAccount.getPseudo())) {
            return "Pseudo déjà utilisé";
        }
        if (userDao.emailExists(userAccount.getEmail())) {
            return "Email déjà utilisé";
        }

        // IMPORTANT (débutant) : on stocke le mot de passe en {noop}
        // -> permet à Spring Security d'accepter le mot de passe sans encoder.
        // (En vrai projet, on utiliserait BCrypt.)
        userAccount.setPassword("{noop}" + userAccount.getPassword());

        // INSERT utilisateur
        userDao.createUser(userAccount);

        // Rôle par défaut : EMPLOYE (peut se connecter et accéder aux pages protégées)
        userDao.addRole(userAccount.getPseudo(), "ROLE_EMPLOYE");

        return null;
    }

    @Override
    public UserAccount readByPseudo(String pseudo) {
        return userDao.readByPseudo(pseudo);
    }
}
