package fr.eni.nasa.bo;

/**
 * Représente un utilisateur de l'application.
 *
 * Ici on garde un objet simple (niveau débutant) :
 * - pseudo : utilisé pour se connecter (login)
 * - email  : info affichée dans le profil
 * - password : mot de passe saisi à l'inscription
 */
public class UserAccount {

    private Long id;
    private String pseudo;
    private String email;
    private String password;

    public UserAccount() {
    }

    public UserAccount(Long id, String pseudo, String email, String password) {
        this.id = id;
        this.pseudo = pseudo;
        this.email = email;
        this.password = password;
    }

    public UserAccount(String pseudo, String email, String password) {
        this.pseudo = pseudo;
        this.email = email;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
